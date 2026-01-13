package com.uisrael.DulceFacil.infraestructura.persistencia.jpa;

import java.io.Serializable;
import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "ins_Pedido")
public class PedidoJpa implements Serializable{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	
	@Column (name = "idPedido")
	private int idPedido;
	
	@Column (name = "fechaPedido")
	private LocalDate fechaPedido;

	@Column (name = "cantidadPedido")
	private int cantidadPedido;


}

