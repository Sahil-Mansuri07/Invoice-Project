package com.sahil.invoice.entity;

import com.sahil.invoice.enums.ShipmentStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.hibernate.annotations.GenericGenerator;

import java.time.LocalDate;
import java.util.UUID;

@Entity
@Data
@Table(name = "shipment_details")
public class ShipmentEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long shipmentId;

    @NotNull(message = "Invoice details are required")
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "invoice_id", nullable = false)
    private InvoiceEntity invoice;

    @NotBlank(message = "Delivery address is required")
    @Column(nullable = false, length = 255)
    private String deliveryAddress;

    @NotNull(message = "Shipment date is required")
    @Column(nullable = false)
    private LocalDate shipmentDate= LocalDate.now();

    @NotNull(message = "Expected delivery date is required")
    @Column(nullable = false)
    private LocalDate expectedDelivery;

    @NotNull(message = "Shipment status is required")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private ShipmentStatus shipmentStatus;

    @Column(nullable = false, unique = true, updatable = false)
    private UUID trackingNumber = UUID.randomUUID();

}
