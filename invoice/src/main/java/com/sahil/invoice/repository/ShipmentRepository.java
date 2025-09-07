package com.sahil.invoice.repository;

import com.sahil.invoice.entity.ShipmentEntity;
import com.sahil.invoice.enums.ShipmentStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ShipmentRepository extends JpaRepository<ShipmentEntity, Long> {

  //public Optional<ShipmentEntity> findByClient_ClientId(UUID clientId);

  public Optional<ShipmentEntity> findByInvoice_InvoiceId(Long invoiceId);

  public Optional<List<ShipmentEntity>> findByShipmentStatus(ShipmentStatus shipmentStatus);

  public Optional<ShipmentEntity> findByTrackingNumber(Long trackingNumber);

  public void deleteByInvoice_InvoiceId(Long invoiceId);
}
