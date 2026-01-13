package com.uisrael.DulceFacil.presentacion.dto.response;

import java.time.LocalDate;

public class EntregaResponseDTO {
	
	private int idEntrega;
	private LocalDate fechaPedido;
	private Boolean estado;
	
	public int getIdEntrega() {
		return idEntrega;
	}
	public void setIdEntrega(int idEntrega) {
		this.idEntrega = idEntrega;
	}
	public LocalDate getFechaPedido() {
		return fechaPedido;
	}
	public void setFechaPedido(LocalDate fechaPedido) {
		this.fechaPedido = fechaPedido;
	}
	public Boolean getEstado() {
		return estado;
	}
	public void setEstado(Boolean estado) {
		this.estado = estado;
	}
	
	

}
