package com.uisrael.DulceFacil.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.DulceFacil.dominio.entidades.Pedido;
import com.uisrael.DulceFacil.infraestructura.persistencia.jpa.PedidoJpa;

@Mapper(componentModel = "spring")
public interface IPedidoJpaMapper {
	
	Pedido toDomain(PedidoJpa entity);
	
	PedidoJpa toEntity(Pedido pedido);

}
