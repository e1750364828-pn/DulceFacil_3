package com.uisrael.DulceFacil.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;


import com.uisrael.DulceFacil.dominio.entidades.Cliente;
import com.uisrael.DulceFacil.infraestructura.persistencia.jpa.ClienteJpa;

@Mapper(componentModel = "spring")
public interface IClienteJpaMapper {
	
	Cliente toDomain(ClienteJpa entity);
	
	ClienteJpa toEntity(Cliente cliente);
	
}
