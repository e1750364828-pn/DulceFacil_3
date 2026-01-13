package com.uisrael.DulceFacil.aplicacion.casosuso.entradas;

import java.util.List;

import com.uisrael.DulceFacil.dominio.entidades.Entrega;

public interface IEntregaUseCase {

	Entrega crear(Entrega entrega);
	Entrega obtenerPorId(int id);
	List<Entrega> listar();
	void eliminar(int id);
}
