package com.sahil.invoice.service;


import com.sahil.invoice.dto.ShipmentDTO;
import com.sahil.invoice.entity.ShipmentEntity;
import com.sahil.invoice.enums.ShipmentStatus;
import com.sahil.invoice.exceptionHandler.InvoiceException;
import com.sahil.invoice.mapper.ShipmentMapper;
import com.sahil.invoice.repository.ShipmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;


@Service
public class ShipmentService {


    @Autowired
    ShipmentRepository shipmentRepository;

    @Autowired
    private ShipmentMapper shipmentMapper;


    //save shipment details
    public ShipmentDTO saveShipment(ShipmentDTO shipmentDTO)
    {
        ShipmentEntity shipment= shipmentMapper.toEntity(shipmentDTO);

        shipmentRepository.save(shipment);

        return shipmentMapper.toDTO(shipment);

    }

    // get all shipments
    public List<ShipmentDTO> getAllShipments()
    {
        List<ShipmentEntity> shipmentEntities = shipmentRepository.findAll();

        if(shipmentEntities.isEmpty()){

            throw new InvoiceException("Shipment not found");

        }

        List<ShipmentDTO> shipmentDTOList = new ArrayList<>();

        for (ShipmentEntity shipmentEntity : shipmentEntities) {

            ShipmentDTO shipmentDTO = shipmentMapper.toDTO(shipmentEntity);

        }

        return shipmentDTOList;
    }

    //get shipment details by shipment id
    public ShipmentDTO getShipmentByShipmentId(Long shipmentId)
    {
        if (shipmentId == null) {
            throw new InvoiceException("Shipment id is required");
        }

        ShipmentEntity shipment= shipmentRepository.findById(shipmentId)
                .orElseThrow(()-> new InvoiceException("No shipments found for the given shipment id"));

        return shipmentMapper.toDTO(shipment);

    }

    //get shipment details by invoice id
    public  ShipmentDTO getShipmentByInvoiceId(UUID invoiceId)
    {

        if (invoiceId == null) {
            throw new InvoiceException("Invoice id is required");
        }

        ShipmentEntity shipment= shipmentRepository.findByInvoice_InvoiceId(invoiceId).orElseThrow(()-> new InvoiceException("No shipments found for the given invoice id"));

        return shipmentMapper.toDTO(shipment);

    }

    //get shipment details by shipment status
    public List<ShipmentDTO> getDetailsByShipmentStatus(ShipmentStatus shipmentStatus)
    {

        if (shipmentStatus == null) {
            throw new InvoiceException("Shipment status is required");
        }

        List<ShipmentEntity> shipment= shipmentRepository.findByShipmentStatus(shipmentStatus).orElseThrow(()-> new InvoiceException("No shipments found for the given status"));

        List<ShipmentDTO> shipmentDTO= new ArrayList<ShipmentDTO>();

        for (ShipmentEntity shipmentEntity : shipment) {
            shipmentDTO.add(shipmentMapper.toDTO(shipmentEntity));
        }
        return shipmentDTO;

    }

    // get shipment details by tracking number
    public ShipmentDTO getShipmentByTrackingNumber(UUID trackingNumber)
    {

        if (trackingNumber == null) {
            throw new InvoiceException("Tracking number is required");
        }

        ShipmentEntity shipment= shipmentRepository.findByTrackingNumber(trackingNumber).orElseThrow(()-> new InvoiceException("No shipments found for the given tracking number"));

        return shipmentMapper.toDTO(shipment);

    }

    // update shipment details
    public ShipmentDTO updateShipmentDetails(ShipmentDTO shipmentDTO)
    {

        if (shipmentDTO.getShipmentId()==null)
        {
            throw new InvoiceException("Shipment Id is required");
        }

        ShipmentEntity shipment= shipmentRepository.findById(shipmentDTO.getShipmentId()).orElseThrow(()-> new InvoiceException("Shipment details not found"));

    /*
        if (shipmentDTO.getShipmentDate() != null) {
            shipment.setShipmentDate(shipmentDTO.getShipmentDate());
        }

    */

        if (shipmentDTO.getStatus()!=null) {
            shipment.setShipmentStatus(shipmentDTO.getStatus());
        }

        if (shipmentDTO.getExpectedDelivery()!=null) {
            shipment.setExpectedDelivery(shipmentDTO.getExpectedDelivery());
        }

       return shipmentMapper.toDTO(shipmentRepository.save(shipment));

    }

    // delete shipment
    public void deleteShipment(UUID invoiceId)
    {
        if (invoiceId == null) {
            throw new InvoiceException("Shipment id is required");
        }
        shipmentRepository.deleteByInvoice_InvoiceId(invoiceId);
    }

    // delete all shipments
    public void deleteAllShipment()
    {
        shipmentRepository.deleteAll();
    }

}
