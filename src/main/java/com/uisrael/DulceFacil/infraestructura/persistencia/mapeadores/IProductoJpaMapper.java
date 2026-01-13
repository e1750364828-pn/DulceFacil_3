package com.uisrael.DulceFacil.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.DulceFacil.dominio.entidades.Producto;
import com.uisrael.DulceFacil.infraestructura.persistencia.jpa.ProductoJpa;


@Mapper(componentModel = "spring")
public interface IProductoJpaMapper {
	
	Producto toDomain(ProductoJpa entity);
	
	ProductoJpa toEntity(Producto producto);

}
