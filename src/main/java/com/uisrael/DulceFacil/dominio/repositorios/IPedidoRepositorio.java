package com.uisrael.DulceFacil.dominio.repositorios;

import java.util.List;
import java.util.Optional;

import com.uisrael.DulceFacil.dominio.entidades.Pedido;

public interface IPedidoRepositorio {
	Pedido guardar (Pedido pedido);
	 
	 Optional<Pedido> buscarPorId(int id);
	 
	 List<Pedido> listarTodos();
	 
	 void eliminar (int id);
	

}
