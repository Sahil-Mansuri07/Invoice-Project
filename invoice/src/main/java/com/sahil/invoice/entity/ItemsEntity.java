package com.sahil.invoice.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.math.BigDecimal;

@Entity
@Data
@Table(name = "invoice_items")
public class ItemsEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long itemId;

    @NotNull(message = "Item name is required")
    private String itemName;

    private String description;

    @NotNull(message = "Item quantity is required")
    @Positive(message = "Quantity must be greater than 0")
    private Integer quantity;

    @NotNull(message = "Unit is required")
    private String unit;

    @NotNull(message = "Item price is required")
    @Positive(message = "Price must be greater than 0")
    private Double pricePerUnit;

    @NotNull(message = "Tax Rate is required")
    @Positive(message = "Tax rate must be greater than or equal to 0")
    private Integer taxRate;

    @NotNull(message = "Final Price is required")
    @Positive(message = "Final price must be greater than 0")
    private Double finalAmount;

    @NotNull(message = "Invoice reference is required")
    @ManyToOne
    @JoinColumn(name = "invoice_id", nullable = false)
    private InvoiceEntity invoice;
}
