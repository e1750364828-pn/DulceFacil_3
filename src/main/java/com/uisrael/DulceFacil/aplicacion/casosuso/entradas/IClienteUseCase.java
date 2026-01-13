package com.uisrael.DulceFacil.aplicacion.casosuso.entradas;

import java.util.List;

import com.uisrael.DulceFacil.dominio.entidades.Cliente;

public interface IClienteUseCase {
	
	Cliente crear(Cliente cliente);
	Cliente obtenerPorId(int id);
	List<Cliente> listar();
	void eliminar(int id);

}
