package com.uisrael.DulceFacil.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.DulceFacil.dominio.entidades.Usuario;
import com.uisrael.DulceFacil.infraestructura.persistencia.jpa.UsuarioJpa;


@Mapper(componentModel = "spring")
public interface IUsuarioJpaMapper {
	Usuario toDomain(UsuarioJpa entity);
	
	UsuarioJpa toEntity(Usuario usuario);

}
