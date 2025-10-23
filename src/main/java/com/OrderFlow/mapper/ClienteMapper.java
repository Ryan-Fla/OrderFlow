package com.OrderFlow.mapper;

import com.OrderFlow.dto.ClienteDTO;
import com.OrderFlow.model.Cliente;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ClienteMapper {
    ClienteDTO toDTO(Cliente entity);
    Cliente toEntity(ClienteDTO dto);
}
