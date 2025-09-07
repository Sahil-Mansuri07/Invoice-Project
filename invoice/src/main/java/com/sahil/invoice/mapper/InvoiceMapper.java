package com.sahil.invoice.mapper;

import com.sahil.invoice.dto.InvoiceDTO;
import com.sahil.invoice.entity.InvoiceEntity;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring", uses = {ClientMapper.class, ItemsMapper.class})
public interface InvoiceMapper {

    InvoiceMapper INSTANCE = Mappers.getMapper(InvoiceMapper.class);

    // Entity -> DTO
    InvoiceDTO toDTO(InvoiceEntity invoiceEntity);

    // DTO -> Entity
    InvoiceEntity toEntity(InvoiceDTO invoiceDTO);
}
