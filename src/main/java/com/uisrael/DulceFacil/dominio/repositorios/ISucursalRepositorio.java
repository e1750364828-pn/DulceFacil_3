package com.uisrael.DulceFacil.dominio.repositorios;

import java.util.List;
import java.util.Optional;

import com.uisrael.DulceFacil.dominio.entidades.Sucursal;

public interface ISucursalRepositorio {
	Sucursal guardar (Sucursal sucursal);
	 
	 Optional<Sucursal> buscarPorId(int id);
	 
	 List<Sucursal> listarTodos();
	 
	 void eliminar (int id);
	

}
