package com.uisrael.DulceFacil.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.DulceFacil.dominio.entidades.Entrega;
import com.uisrael.DulceFacil.infraestructura.persistencia.jpa.EntregaJpa;

@Mapper(componentModel = "spring")
public interface IEntregaJpaMapper {
	
	Entrega toDomain(EntregaJpa entity);
	
	EntregaJpa toEntity(Entrega entrega);
	
}