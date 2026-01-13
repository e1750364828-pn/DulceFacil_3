package com.uisrael.DulceFacil.presentacion.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.DulceFacil.dominio.entidades.Cliente;
import com.uisrael.DulceFacil.presentacion.dto.request.ClienteRequestDTO;
import com.uisrael.DulceFacil.presentacion.dto.response.ClienteResponseDTO;

@Mapper(componentModel = "spring")
public interface IClienteDtoMapper {
	
	Cliente toDomain(ClienteRequestDTO dto);
	
	ClienteResponseDTO toResponseDto(Cliente cliente);
	

}
