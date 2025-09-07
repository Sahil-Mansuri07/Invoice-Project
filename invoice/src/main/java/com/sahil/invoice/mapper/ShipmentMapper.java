package com.sahil.invoice.mapper;

import com.sahil.invoice.dto.ShipmentDTO;
import com.sahil.invoice.entity.ShipmentEntity;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;


@Mapper(componentModel = "spring")
public interface ShipmentMapper {

    ShipmentMapper mapper = Mappers.getMapper(ShipmentMapper.class);

    // Entity -> DTO
    ShipmentDTO toDTO(ShipmentEntity shipmentEntity);

    // DTO -> Entity
    ShipmentEntity toEntity(ShipmentDTO shipmentDTO);

}
