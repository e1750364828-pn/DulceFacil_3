package com.uisrael.DulceFacil.dominio.entidades;

import java.io.Serializable;

public class Cliente implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private final int idCliente;
	private final String nombre;
	private final String apellido;
	private final String tipoCliente;
	private final String direccionCliente;
	private final int telefono;
	
	public Cliente(int idCliente, String nombre, String apellido, String tipoCliente, String direccionCliente,
			int telefono) {
	
		this.idCliente = idCliente;
		this.nombre = nombre;
		this.apellido = apellido;  
		this.tipoCliente = tipoCliente;
		this.direccionCliente = direccionCliente;
		this.telefono = telefono;
		
		
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public int getIdCliente() {
		return idCliente;
	}

	public String getNombre() {
		return nombre;
	}

	public String getApellido() {
		return apellido;
	}

	public String getTipoCliente() {
		return tipoCliente;
	}

	public String getDireccionCliente() {
		return direccionCliente;
	}

	public int getTelefono() {
		return telefono;
	}
	
	
}
