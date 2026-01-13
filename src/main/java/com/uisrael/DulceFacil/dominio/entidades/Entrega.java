package com.uisrael.DulceFacil.dominio.entidades;

import java.io.Serializable;
import java.time.LocalDate;

public class Entrega implements Serializable{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private final int idEntrega;
	private final LocalDate fechaPedido;
	private final Boolean estado;
	
	public Entrega(int idEntrega, LocalDate fechaPedido, Boolean estado) {
	
		this.idEntrega = idEntrega;
		this.fechaPedido = fechaPedido;
		this.estado = estado;
		
		
	}
	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	public int getIdEntrega() {
		return idEntrega;
	}
	public LocalDate getFechaPedido() {
		return fechaPedido;
	}
	public Boolean getEstado() {
		return estado;
	}
	
	
	

}
