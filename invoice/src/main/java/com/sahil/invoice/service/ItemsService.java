package com.sahil.invoice.service;

import com.sahil.invoice.dto.ItemsDTO;
import com.sahil.invoice.entity.ItemsEntity;
import com.sahil.invoice.exceptionHandler.InvoiceException;
import com.sahil.invoice.mapper.ItemsMapper;
import com.sahil.invoice.repository.ItemsRepository;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.net.http.HttpRequest;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class ItemsService {

    @Autowired
    ItemsRepository itemRepository;

    @Autowired
    HttpSession session;

    @Autowired
    ItemsMapper itemsMapper;

    Double totalAmount=0.0;

    // Save invoice item
// Save invoice item
    @Transactional
    public ItemsDTO saveInvoiceItem(ItemsDTO itemsDTO) {

        if (itemsDTO == null) {
            throw new InvoiceException("Please enter valid data");
        }

        // Final Amount Calculation
        double quantity = itemsDTO.getQuantity();
        double unitPrice = itemsDTO.getPricePerUnit();
        double taxRate = itemsDTO.getTaxRate();

        double subTotal = quantity * unitPrice;
        double taxAmount = (subTotal * taxRate) / 100;
        double finalAmount = subTotal + taxAmount;

        itemsDTO.setFinalAmount(finalAmount);

        Double sessionTotal = (Double) session.getAttribute("totalAmount");
        if (sessionTotal == null) {
            sessionTotal = 0.0;
        }

        sessionTotal += finalAmount;

        session.setAttribute("totalAmount", sessionTotal);

        totalAmount = sessionTotal;

        // Convert DTO → Entity
        ItemsEntity itemsEntity = itemsMapper.toEntity(itemsDTO);

        // Save the item
        ItemsEntity savedItem = itemRepository.save(itemsEntity);

        return itemsMapper.toDTO(savedItem);
    }



    // Get items by invoice ID
    public List<ItemsDTO> getItemsByInvoiceId(UUID invoiceId) {
        if (invoiceId == null) {
            throw new InvoiceException("Please enter a valid invoiceId");
        }

        List<ItemsEntity> items = itemRepository.findByInvoice_InvoiceId(invoiceId).orElseThrow(()-> new InvoiceException("Items not found"));

        List<ItemsDTO> itemsDTOs = new ArrayList<>();
        for (ItemsEntity itemsEntity : items) {
            ItemsDTO item = itemsMapper.toDTO(itemsEntity);
            itemsDTOs.add(item);
        }
        return itemsDTOs;
    }

    // Update item by item id
    @Transactional
    public ItemsDTO updateItem(ItemsDTO itemsDTO) {

       if (itemsDTO == null) {
           throw new InvoiceException("Invalid data");
       }

        // Fetch existing item
        ItemsEntity existingItem = itemRepository.findById(itemsDTO.getItemId())
                .orElseThrow(() -> new InvoiceException("Item not found"));

        // Update fields directly from DTO
        existingItem.setItemName(itemsDTO.getItemName());
        existingItem.setDescription(itemsDTO.getDescription());
        existingItem.setQuantity(itemsDTO.getQuantity());
        existingItem.setUnit(itemsDTO.getUnit());
        existingItem.setPricePerUnit(itemsDTO.getPricePerUnit());
        existingItem.setTaxRate(itemsDTO.getTaxRate());

        // Recalculate Final Amount
        double quantity = itemsDTO.getQuantity();
        double unitPrice = itemsDTO.getPricePerUnit();
        double taxRate = itemsDTO.getTaxRate();
        double subTotal = quantity * unitPrice;
        double taxAmount = (subTotal * taxRate) / 100;
        double finalAmount = subTotal + taxAmount;
        existingItem.setFinalAmount(finalAmount);

        // Save updated entity
        ItemsEntity updatedItem = itemRepository.save(existingItem);

        // Update invoice total after item update
        UUID invoiceId = updatedItem.getInvoice().getInvoiceId();
      //  invoiceService.updateInvoiceTotal(invoiceId);

        // Convert to DTO and return
        return itemsMapper.toDTO(updatedItem);
    }


    // Delete items by Invoice Id
    @Transactional
    public synchronized void deleteItemsByInvoiceId(UUID invoiceId) {
        if (invoiceId == null) {
            throw new InvoiceException("Please enter valid invoice id");
        }

        List<ItemsEntity> items = itemRepository.findByInvoice_InvoiceId(invoiceId)
                .orElseThrow(() -> new InvoiceException("Items not found"));

        itemRepository.deleteAll(new ArrayList<>(items));
    }


    //  Delete all items
    public void deleteAllItems() {
        List<ItemsEntity> allItems = itemRepository.findAll();

        if (allItems.isEmpty()) {
            throw new InvoiceException("No items found");
        }

        itemRepository.deleteAll(allItems);
    }
}
