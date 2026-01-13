package com.uisrael.DulceFacil.dominio.entidades;

import java.io.Serializable;

public class DetallePedido implements Serializable{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private final int idDetallePedido;
	private final int total;
	private final String estadoPedido;
	private final int precioPedido;
	
	public DetallePedido(int idDetallePedido, int total, String estadoPedido, int precioPedido) {
	
		this.idDetallePedido = idDetallePedido;
		this.total = total;
		this.estadoPedido = estadoPedido;
		this.precioPedido = precioPedido;
		
		
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public int getIdDetallePedido() {
		return idDetallePedido;
	}

	public int getTotal() {
		return total;
	}

	public String getEstadoPedido() {
		return estadoPedido;
	}

	public int getPrecioPedido() {
		return precioPedido;
	}
	
	

}
