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
@Table(name = "ins_Sucursal")
public class SucursalJpa implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	
	@Column (name = "idSucursal")
	private int idSucursal;
	
	@Column (name = "nombreSucursal")
	private String nombreSucursal;
	
	@Column (name = "ubicacionSucursal")
	private String ubicacionSucursal;
	
	@Column (name = "telefono")
	private int telefono;

}
