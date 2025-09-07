package com.sahil.invoice.mapper;

import com.sahil.invoice.dto.ClientDTO;
import com.sahil.invoice.entity.ClientEntity;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;


@Mapper(componentModel = "spring")
public interface ClientMapper {




        ClientMapper clientMapper = Mappers.getMapper(ClientMapper.class);

        // Entity -> DTO
        ClientDTO toDTO(ClientEntity clientEntity);

        // DTO -> Entity
        ClientEntity toEntity(ClientDTO clientDTO);


    }