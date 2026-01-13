package com.uisrael.DulceFacil.dominio.entidades;

import java.io.Serializable;
import java.time.LocalDate;

public class Pedido implements Serializable  {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private final int idPedido;
	private final LocalDate fechaPedido;
	private final int cantidadPedido;
	
	public Pedido(int idPedido, LocalDate fechaPedido, int cantidadPedido) {
		
		this.idPedido = idPedido;
		this.fechaPedido = fechaPedido;
		this.cantidadPedido = cantidadPedido;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public int getIdPedido() {
		return idPedido;
	}

	public LocalDate getFechaPedido() {
		return fechaPedido;
	}

	public int getCantidadPedido() {
		return cantidadPedido;
	}
	


}
