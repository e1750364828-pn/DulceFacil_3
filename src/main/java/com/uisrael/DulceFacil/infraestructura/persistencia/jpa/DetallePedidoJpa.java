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
@Table(name = "ins_DetallePedido")
public class DetallePedidoJpa implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	
	@Column (name = "idDetallePedido")
	private int idDetallePedido;
	
	@Column (name = "total")
	private int total;
	
	@Column (name = "estadoPedido")
	private String estadoPedido;
	
	@Column (name = "precioPedido")
	private int precioPedido;

}
