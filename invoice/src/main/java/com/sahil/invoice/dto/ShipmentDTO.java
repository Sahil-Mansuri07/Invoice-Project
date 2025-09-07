package com.sahil.invoice.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.sahil.invoice.enums.ShipmentStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.time.LocalDate;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ShipmentDTO {

    private Long shipmentId;

    @NotNull(message = "Invoice details are required")
    private InvoiceDTO invoiceDTO;

    @NotBlank(message = "Delivery address is required")
    @Size(max = 255, message = "Delivery address must be at most 255 characters")
    private String deliveryAddress;

    @NotNull(message = "Shipment date is required")
    private LocalDate shipmentDate;

    @NotNull(message = "Expected delivery date is required")
    private LocalDate expectedDelivery;

    @NotNull(message = "Shipment status is required")
    private ShipmentStatus status;

    private UUID trackingNumber = UUID.randomUUID();
}
