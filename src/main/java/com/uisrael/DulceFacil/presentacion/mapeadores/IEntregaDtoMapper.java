package com.uisrael.DulceFacil.presentacion.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.DulceFacil.dominio.entidades.Entrega;
import com.uisrael.DulceFacil.presentacion.dto.request.EntregaRequestDTO;
import com.uisrael.DulceFacil.presentacion.dto.response.EntregaResponseDTO;

@Mapper(componentModel = "spring")
public interface IEntregaDtoMapper {

	Entrega toDomain(EntregaRequestDTO dto);
	
	EntregaResponseDTO toResponseDto(Entrega entrega);
	
}
