package com.sahil.invoice.controller;


import com.sahil.invoice.dto.InvoiceDTO;
import com.sahil.invoice.enums.InvoiceStatus;
import com.sahil.invoice.service.InvoiceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/invoiceHome")
public class InvoiceController {


    @Autowired
    InvoiceService invoiceService;


    // save invoice
    @PostMapping("/saveInvoice")
    public ResponseEntity<InvoiceDTO> saveInvoice(@RequestBody InvoiceDTO invoiceDTO)
    {
        InvoiceDTO savedInvoice= invoiceService.saveInvoice(invoiceDTO);

        return ResponseEntity.ok(savedInvoice);
    }


    // get all invoices
    @GetMapping("/getAllInvoice")
    public ResponseEntity<List<InvoiceDTO>> getAllInvoice()
    {
        List<InvoiceDTO> allInvoices= invoiceService.getAllInvoices();
        return ResponseEntity.ok(allInvoices);

    }


    // get invoice by invoice id
    @GetMapping("/getByInvoiceId/{invoiceId}")
    public ResponseEntity<InvoiceDTO> getInvoiceById(@PathVariable UUID invoiceId)
    {
        InvoiceDTO invoice= invoiceService.getInvoiceByInvoiceId(invoiceId);
        return ResponseEntity.ok(invoice);
    }


    // get invoice by client id
    @GetMapping("/getByClientId/{clientId}")
    public ResponseEntity<InvoiceDTO>  getInvoiceByClientId(@PathVariable UUID clientId)
    {
        InvoiceDTO invoice= invoiceService.getInvoiceByClientId(clientId);
        return ResponseEntity.ok(invoice);

    }


    // get invoice by client name
    @GetMapping("/getByClientName/{clientName}")
    public ResponseEntity<List<InvoiceDTO>> getInvoiceByClientName(@PathVariable String clientName)
    {
        List<InvoiceDTO> invoices= invoiceService.getInvoiceByName( clientName);

        return ResponseEntity.ok(invoices);

    }


    // get invoice by invoice date
    @GetMapping("/getByInvoiceDate/{invoiceDate}")
    public ResponseEntity<List<InvoiceDTO>> getInvoiceByInvoiceDate(@PathVariable LocalDate invoiceDate)
    {
        List<InvoiceDTO> invoices= invoiceService.getByInvoiceDate(invoiceDate);
        return ResponseEntity.ok(invoices);
    }




    // get invoice by due date
    @GetMapping("/getByDueDate/{dueDate}")
    public ResponseEntity<List<InvoiceDTO>> getInvoiceByDueDate(@PathVariable LocalDate dueDate)
    {
        List<InvoiceDTO> invoices= invoiceService.getByDueDate(dueDate);
        return ResponseEntity.ok(invoices);
    }



    // get invoice by amount status
    @GetMapping("/invoiceByStatus/{amountStatus}")
    public ResponseEntity<List<InvoiceDTO>> getInvoiceByStatus(@PathVariable InvoiceStatus amountStatus)
    {
        List<InvoiceDTO> invoices= invoiceService.getByAmountStatus(amountStatus);
        return ResponseEntity.ok(invoices);
    }



    // update invoice details
    @PutMapping("/updateInvoice")
    public ResponseEntity<InvoiceDTO> updateInvoice(@RequestBody InvoiceDTO invoiceDTO)
    {
        InvoiceDTO updatedInvoice= invoiceService.updateInvoiceDetails(invoiceDTO);
        return ResponseEntity.ok(updatedInvoice);
    }



    // delete single invoice
    @DeleteMapping("/deleteByInvoiceId/{invoiceId}")
    public ResponseEntity<String>  deleteByInvoiceId(@PathVariable UUID invoiceId)
    {
        invoiceService.deleteByInvoiceId(invoiceId);
        return ResponseEntity.ok("Deleted");
    }


    // delete all invoices
    @DeleteMapping("/deleteAllInvoices")
    public ResponseEntity<String> deleteAllInvoices()
    {
        invoiceService.deleteAllInvoices();
        return ResponseEntity.ok("Deleted");
    }


}
