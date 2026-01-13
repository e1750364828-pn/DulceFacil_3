package com.uisrael.DulceFacil.dominio.entidades;

import java.io.Serializable;

public class Producto implements Serializable{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private final int idProducto;
	private final String nombreProdcuto;
	private final int precio;
	private final int stock;
	
	public Producto(int idProducto, String nombreProdcuto, int precio, int stock) {
		
		this.idProducto = idProducto;
		this.nombreProdcuto = nombreProdcuto;
		this.precio = precio;
		this.stock = stock;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public int getIdProducto() {
		return idProducto;
	}

	public String getNombreProdcuto() {
		return nombreProdcuto;
	}

	public int getPrecio() {
		return precio;
	}

	public int getStock() {
		return stock;
	}
	
	
	
	
	
	

}
