package com.sahil.invoice.entity;


import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.sahil.invoice.enums.AmountStatus;
import com.sahil.invoice.enums.InvoiceStatus;
import com.sahil.invoice.enums.TransactionType;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.hibernate.annotations.GenericGenerator;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Entity
@Data
@Table(name="invoices")
public class InvoiceEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(updatable = false, nullable = false)
    private Long invoiceId;

    @NotNull
    @ManyToOne
    @JoinColumn(name = "client_id")
    private ClientEntity client;

    @NotNull(message = "Invoice Date is required")
    private LocalDate invoiceDate = LocalDate.now();

    private LocalDate dueDate;

    @NotNull(message = "Total Amount is required")
    private Double totalAmount;

    @NotNull(message = "Amount status is required")
    private AmountStatus  amountStatus;

    @NotNull(message = "Transaction Type is required")
    private TransactionType  transactionType;

    private String note;

    @OneToMany(mappedBy = "invoice", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    @JsonManagedReference
    private List<ItemsEntity> invoiceItems;

    @NotNull(message = "Invoice Status is required")
    @Enumerated(EnumType.STRING)
    private InvoiceStatus status;

}
