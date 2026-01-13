package com.uisrael.DulceFacil.dominio.entidades;

import java.io.Serializable;


public class Sucursal implements Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private final int idSucursal;
	private final String nombreSucursal;
	private final String ubicacionSucursal;
	private final int telefono;
	
	public Sucursal(int idSucursal, String nombreSucursal, String ubicacionSucursal, int telefono) {
	
		this.idSucursal = idSucursal;
		this.nombreSucursal = nombreSucursal;
		this.ubicacionSucursal = ubicacionSucursal;
		this.telefono = telefono;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public int getIdSucursal() {
		return idSucursal;
	}

	public String getNombreSucursal() {
		return nombreSucursal;
	}

	public String getUbicacionSucursal() {
		return ubicacionSucursal;
	}

	public int getTelefono() {
		return telefono;
	}
	
	

	

}
