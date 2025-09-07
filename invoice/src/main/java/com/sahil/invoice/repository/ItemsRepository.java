package com.sahil.invoice.repository;

import com.sahil.invoice.entity.ItemsEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ItemsRepository extends JpaRepository<ItemsEntity, Long> {

    // Get all items by Invoice
    Optional<List<ItemsEntity>> findByInvoice_InvoiceId(Long invoiceId);

    void deleteByInvoiceId(Long invoiceId);
}
