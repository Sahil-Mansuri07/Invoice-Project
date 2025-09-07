package com.sahil.invoice.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.sahil.invoice.enums.AmountStatus;
import com.sahil.invoice.enums.InvoiceStatus;
import com.sahil.invoice.enums.TransactionType;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class InvoiceDTO {

    private Long invoiceId;

    @NotNull(message = "Client details are required")
    private ClientDTO clientDTO;

    @NotNull(message = "Invoice date is required")
    private LocalDate invoiceDate= LocalDate.now();

    @NotNull(message = "Due date is required")
    private LocalDate dueDate;

    @NotNull(message = "Total amount is required")
    private Double totalAmount;

    @NotNull(message = "Amount status is required")
    private AmountStatus amountStatus;

    @NotNull(message = "Transaction Type is required")
    private TransactionType transactionType;

    private String note;

    private List<ItemsDTO> invoiceItems = new ArrayList<>();

    private ShipmentDTO shipment;

    @NotNull(message = "Invoice status is required")
    private InvoiceStatus status;
}
