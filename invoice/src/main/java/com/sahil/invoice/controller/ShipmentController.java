package com.sahil.invoice.controller;


import com.sahil.invoice.dto.ShipmentDTO;
import com.sahil.invoice.enums.ShipmentStatus;
import com.sahil.invoice.service.ShipmentService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;


@RestController
@RequestMapping("/shipmentHome")
public class ShipmentController {

     @Autowired
     ShipmentService shipmentService;


       // save shipment details
      @PostMapping("/saveShipment")
    public ResponseEntity<ShipmentDTO> saveShipment(@RequestBody ShipmentDTO shipmentDTO)
    {
        ShipmentDTO savedShipment= shipmentService.saveShipment(shipmentDTO);
        return ResponseEntity.ok(savedShipment);
    }


      // get all shipment details
    @GetMapping("/getAllShipment")
    public ResponseEntity<List<ShipmentDTO>> getAllShipment()
    {
        List<ShipmentDTO> allShipments= shipmentService.getAllShipments();
        return ResponseEntity.ok(allShipments);

    }


     // get shipment details by invoice id
    @GetMapping("/getShipmentByInvoiceId/{invoiceId}")
    public ResponseEntity<ShipmentDTO> getShipmentByInvoiceId(@PathVariable UUID invoiceId)
    {
        ShipmentDTO shipment= shipmentService.getShipmentByInvoiceId(invoiceId);
        return ResponseEntity.ok(shipment);
    }



    // get shipment details by shipment status
    @GetMapping("/getShipmentByStatus/{status}")
    public ResponseEntity<List<ShipmentDTO>>  getShipmentByStatus(@PathVariable ShipmentStatus status)
    {
        List<ShipmentDTO> shipments= shipmentService.getDetailsByShipmentStatus(status);

        return  ResponseEntity.ok(shipments);
    }


    // get shipment details by tracking number
    @GetMapping("/getShipmentByTrackNumber/{trackNumber}")
    public ResponseEntity<ShipmentDTO> getShipmentByTrackNumber(@PathVariable UUID trackNumber)
    {
        ShipmentDTO shipment= shipmentService.getShipmentByTrackingNumber(trackNumber);

        return ResponseEntity.ok(shipment);

    }



    // update shipment details
    @PutMapping("/updateShipment")
    public ResponseEntity<ShipmentDTO> updateShipment(@RequestBody ShipmentDTO shipmentDTO)
    {
        ShipmentDTO updatedShipment= shipmentService.updateShipmentDetails(shipmentDTO);

        return ResponseEntity.ok(updatedShipment);
    }




    // delete shipment details by invoice id
    @DeleteMapping("/deleteShipmentByInvoiceId/{invoiceId}")
    public ResponseEntity<String> deleteShipmentByInvoiceId(@PathVariable UUID invoiceId)
    {
        shipmentService.deleteShipment(invoiceId);

        return ResponseEntity.ok("Deleted");
    }



    // delete all shipments
    @DeleteMapping("/deleteAllShipment")
    public ResponseEntity<String> deleteAllShipment()
    {
        shipmentService.deleteAllShipment();
        return ResponseEntity.ok("Deleted");
    }


}
