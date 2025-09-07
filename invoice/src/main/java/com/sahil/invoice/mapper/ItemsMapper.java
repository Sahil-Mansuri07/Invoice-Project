package com.sahil.invoice.mapper;

import com.sahil.invoice.dto.ItemsDTO;
import com.sahil.invoice.entity.ClientEntity;
import com.sahil.invoice.entity.ItemsEntity;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;


@Mapper(componentModel = "spring")
public interface ItemsMapper {

ItemsMapper mapper = Mappers.getMapper(ItemsMapper.class);

     // Entity -> DTO
    ItemsDTO toDTO(ItemsEntity itemsEntity);

     // DTO -> Entity
    ItemsEntity toEntity(ItemsDTO itemsDTO);


}
