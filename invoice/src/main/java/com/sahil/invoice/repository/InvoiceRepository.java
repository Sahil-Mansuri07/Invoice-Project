package com.sahil.invoice.repository;

import com.sahil.invoice.entity.InvoiceEntity;
import com.sahil.invoice.enums.InvoiceStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface InvoiceRepository extends JpaRepository<InvoiceEntity, Long> {

    public Optional<List<InvoiceEntity>> findByClient_Name(String clientName);

    public Optional<InvoiceEntity> findByClient_ClientId(Long clientId);

    public Optional<List<InvoiceEntity>> findByInvoiceDate(LocalDate invoiceDate);

    public Optional<List<InvoiceEntity>> findByDueDate(LocalDate duedate);

    public Optional<List<InvoiceEntity>> findByStatus(InvoiceStatus status);

    public void deleteByClient_ClientId(Long clientId);

}
