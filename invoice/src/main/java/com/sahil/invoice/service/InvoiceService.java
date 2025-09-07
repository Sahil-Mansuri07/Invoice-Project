package com.sahil.invoice.service;


import com.sahil.invoice.dto.InvoiceDTO;
import com.sahil.invoice.entity.InvoiceEntity;
import com.sahil.invoice.entity.ItemsEntity;
import com.sahil.invoice.enums.InvoiceStatus;
import com.sahil.invoice.exceptionHandler.InvoiceException;
import com.sahil.invoice.mapper.InvoiceMapper;
import com.sahil.invoice.repository.InvoiceRepository;
import com.sahil.invoice.repository.ItemsRepository;
import jakarta.servlet.http.HttpSession;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class InvoiceService {


    @Autowired
    InvoiceRepository invoiceRepository;

    @Autowired
    ItemsRepository itemsRepository;

    @Autowired
    InvoiceMapper invoiceMapper;

    // save invoice to database
    public InvoiceDTO saveInvoice(InvoiceDTO invoiceDTO) {




    }





    // get all invoices


    // get invoice by invoice id



    // get invoice by client id






    // get invoices by client name



    // get invoice by invoice date





    // get invoice by due date




    // get invoice by  amount status paid/unpaid/partial






    // update invoice details





     // delete all invoices

    public void deleteAllInvoices()
    {

        invoiceRepository.deleteAll();

    }


}
