package com.uisrael.DulceFacil.infraestructura.persistencia.jpa;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;


@Data
@Entity
@Table(name = "ins_Producto")
public class ProductoJpa implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	
	@Column (name = "idProducto")
	private int idProducto;
	
	@Column (name = "nombreProducto")
	private String nombreProdcuto;
	
	@Column (name = "precio")
	private int precio;
	
	@Column (name = "stock")
	private int stock;

}
