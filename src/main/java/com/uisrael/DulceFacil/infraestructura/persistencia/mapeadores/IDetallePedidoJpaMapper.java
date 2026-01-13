package com.uisrael.DulceFacil.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.DulceFacil.dominio.entidades.DetallePedido;
import com.uisrael.DulceFacil.infraestructura.persistencia.jpa.DetallePedidoJpa;

@Mapper(componentModel = "spring")
public interface IDetallePedidoJpaMapper {
	
	DetallePedido toDomain(DetallePedidoJpa entity);
	
	DetallePedidoJpa toEntity(DetallePedido detallePedido);

}
