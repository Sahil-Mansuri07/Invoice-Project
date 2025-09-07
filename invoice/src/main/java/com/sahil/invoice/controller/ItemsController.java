package com.sahil.invoice.controller;


import com.sahil.invoice.dto.ItemsDTO;
import com.sahil.invoice.exceptionHandler.InvoiceException;
import com.sahil.invoice.service.ItemsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/itemsHome")
public class ItemsController {

    @Autowired
    ItemsService itemsService;

    // save item
    @PostMapping("/saveItems")
    public ResponseEntity<ItemsDTO> saveItem(@RequestBody ItemsDTO itemsDTO) {
        try {
            if (itemsDTO == null) {
          throw new InvoiceException("Invalid data");
          }

            ItemsDTO savedItem = itemsService.saveInvoiceItem(itemsDTO);

            return new ResponseEntity<>(savedItem, HttpStatus.CREATED);

        } catch (Exception e) {
        throw new InvoiceException("Something went wrong");
        }
    }


    //get items by invoice id
    @GetMapping("/itemsByInvoiceId/{invoiceId}")
    public ResponseEntity<List<ItemsDTO>> getItemsByInvoiceId(@PathVariable UUID invoiceId)
    {

        if (invoiceId == null) {
           throw new InvoiceException("Invalid Id");
        }

try {
    List<ItemsDTO> items = itemsService.getItemsByInvoiceId(invoiceId);

    if (items == null) {
        throw new InvoiceException("Items not found");
    }

    return new ResponseEntity<>(items, HttpStatus.OK);
}
catch (Exception e) {
    throw new InvoiceException("Something went wrong");
}
    }


    // update item details
    @PutMapping("/updateItem")
    public ResponseEntity<ItemsDTO> updateDetails(@RequestBody ItemsDTO itemsDTO)
    {
        if (itemsDTO == null) {
           throw new InvoiceException("Invalid data");
        }
try {

    ItemsDTO item = itemsService.updateItem(itemsDTO);

    return new ResponseEntity<>(item, HttpStatus.OK);
}
catch (Exception e) {
    throw new InvoiceException("Something went wrong");
}
    }


     // delete items by invoice id
    @DeleteMapping("/deteItemsByInvoiceID/{invoiceId}")
    public ResponseEntity<ItemsDTO> deleteItemsByInvoiceId(@PathVariable UUID invoiceId) {
        if (invoiceId == null) {
            throw new InvoiceException("Invalid Id");
        }

        try {
            itemsService.deleteItemsByInvoiceId(invoiceId);
            return new ResponseEntity<>(HttpStatus.OK);
        } catch (Exception e) {
           throw new InvoiceException("Something went wrong");
        }
    }


    //delete all items
    @DeleteMapping("/deleteAllItems")
    public ResponseEntity<ItemsDTO> deleteAllItems()
    {
        try {
            itemsService.deleteAllItems();
            return new ResponseEntity<>(HttpStatus.OK);
        }
        catch (Exception e) {
           throw new InvoiceException("Something went wrong");
        }
    }

}