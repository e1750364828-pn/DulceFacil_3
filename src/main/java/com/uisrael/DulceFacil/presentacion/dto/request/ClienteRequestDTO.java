package com.uisrael.DulceFacil.presentacion.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ClienteRequestDTO {

	
	@NotBlank
	private int idCliente;
	@NotBlank
	private String nombre;
	@NotBlank
	private String apellido;
	@NotBlank
	private String tipoCliente;
	@NotBlank
	private String direccionCliente;
	@NotBlank
	private int telefono;
}
