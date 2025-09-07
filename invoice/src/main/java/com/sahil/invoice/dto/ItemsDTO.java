package com.sahil.invoice.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ItemsDTO {

    private Long itemId;

    @NotBlank(message = "Item name is required")
    @Size(max = 150, message = "Item name must be at most 150 characters")
    private String itemName;

    @Size(max = 255, message = "Description must be at most 255 characters")
    private String description;

    @NotNull(message = "Quantity is required")
    @Min(value = 1, message = "Quantity must be at least 1")
    private Integer quantity;

    @NotBlank(message = "Unit is required")
    private String unit;

    @NotNull(message = "Price is required")
    @DecimalMin(value = "0.0", inclusive = false, message = "Price must be positive")
    private Double pricePerUnit;

    @NotNull(message = "Tax rate is required")
    @Min(value = 0, message = "Tax rate cannot be negative")
    private Integer taxRate;

    @NotNull(message = "Final price is required")
    @DecimalMin(value = "0.0", inclusive = false, message = "Final price must be positive")
    private Double finalAmount;

    @NotNull(message = "Invoice details are required")
    private InvoiceDTO invoiceDTO;
}
