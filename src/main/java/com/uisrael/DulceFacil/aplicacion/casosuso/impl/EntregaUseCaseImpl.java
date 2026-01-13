package com.uisrael.DulceFacil.aplicacion.casosuso.impl;

import java.util.List;

import com.uisrael.DulceFacil.aplicacion.casosuso.entradas.IEntregaUseCase;
import com.uisrael.DulceFacil.dominio.entidades.Entrega;
import com.uisrael.DulceFacil.dominio.repositorios.IEntregaRepositorio;

public class EntregaUseCaseImpl implements IEntregaUseCase{

	private final IEntregaRepositorio repositorio;
	
	
	
	public EntregaUseCaseImpl(IEntregaRepositorio repositorio) {
		
		this.repositorio = repositorio;
	}

	@Override
	public Entrega crear(Entrega entrega) {
		return repositorio.guardar(entrega);
	}

	@Override
	public Entrega obtenerPorId(int id) {
		return repositorio.buscarPorId(id).orElseThrow(() -> new RuntimeException("Entrega no encontrado") );
	}

	@Override
	public List<Entrega> listar() {
		return repositorio.listarTodos();
	}

	@Override
	public void eliminar(int id) {
		repositorio.eliminar(id);
		
	}

}
