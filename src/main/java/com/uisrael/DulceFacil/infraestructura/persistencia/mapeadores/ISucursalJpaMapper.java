package com.uisrael.DulceFacil.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.DulceFacil.dominio.entidades.Sucursal;
import com.uisrael.DulceFacil.infraestructura.persistencia.jpa.SucursalJpa;


@Mapper(componentModel = "spring")
public interface ISucursalJpaMapper {
	
	Sucursal toDomain(SucursalJpa entity);
	
	SucursalJpa toEntity(Sucursal sucursal);

}
