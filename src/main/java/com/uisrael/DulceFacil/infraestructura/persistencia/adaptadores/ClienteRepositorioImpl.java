package com.uisrael.DulceFacil.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import com.uisrael.DulceFacil.dominio.entidades.Cliente;
import com.uisrael.DulceFacil.dominio.repositorios.IClienteRepositorio;
import com.uisrael.DulceFacil.infraestructura.persistencia.jpa.ClienteJpa;
import com.uisrael.DulceFacil.infraestructura.persistencia.mapeadores.IClienteJpaMapper;
import com.uisrael.DulceFacil.infraestructura.repositorio.IClienteJpaRepositorio;

public class ClienteRepositorioImpl implements IClienteRepositorio {

	private final IClienteJpaRepositorio jpaRepository;
	private final IClienteJpaMapper entityMapper;
	
	public ClienteRepositorioImpl(IClienteJpaRepositorio jpaRepository, IClienteJpaMapper entityMapper) {
		super();
		this.jpaRepository = jpaRepository;
		this.entityMapper = entityMapper;
	}

	@Override
	public Cliente guardar(Cliente cliente) {
		ClienteJpa entity= entityMapper.toEntity(cliente);
		ClienteJpa guardado= jpaRepository.save(entity); //insert
		return entityMapper.toDomain(guardado);
		
	}

	@Override
	public Optional<Cliente> buscarPorId(int id) {
		
		return jpaRepository.findById(id).map(entityMapper:: toDomain);
	}

	@Override
	public List<Cliente> listarTodos() {
		
		return jpaRepository.findAll().stream().map(entityMapper:: toDomain).toList();
	}

	@Override
	public void eliminar(int id) {
		jpaRepository.deleteById(id);
	}

}
