package com.uisrael.DulceFacil.dominio.repositorios;

import java.util.List;
import java.util.Optional;

import com.uisrael.DulceFacil.dominio.entidades.DetallePedido;

public interface IDetallePedidoRepositorio {

	DetallePedido guardar (DetallePedido detallePedido);
	 
	 Optional<DetallePedido> buscarPorId(int id);
	 
	 List<DetallePedido> listarTodos();
	 
	 void eliminar (int id);
	
}
