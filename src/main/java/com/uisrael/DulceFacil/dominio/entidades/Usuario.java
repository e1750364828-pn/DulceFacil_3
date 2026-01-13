package com.uisrael.DulceFacil.dominio.entidades;

import java.io.Serializable;

public class Usuario implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private final int idUsuario;
	private final String nombreUsuario;
	private final String rolUsuario;
	private final String emailUsuario;
	
	public Usuario(int idUsuario, String nombreUsuario, String rolUsuario, String emailUsuario) {
		
		this.idUsuario = idUsuario;
		this.nombreUsuario = nombreUsuario;
		this.rolUsuario = rolUsuario;
		this.emailUsuario = emailUsuario;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public int getIdUsuario() {
		return idUsuario;
	}

	public String getNombreUsuario() {
		return nombreUsuario;
	}

	public String getRolUsuario() {
		return rolUsuario;
	}

	public String getEmailUsuario() {
		return emailUsuario;
	}
	
	
	

}
