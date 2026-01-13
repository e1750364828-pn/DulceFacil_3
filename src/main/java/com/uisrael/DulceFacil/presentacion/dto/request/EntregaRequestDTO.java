package com.uisrael.DulceFacil.presentacion.dto.request;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class EntregaRequestDTO {
	
	@NotBlank
	private int idEntrega;
	@NotBlank
	private LocalDate fechaPedido;
	@NotBlank
	private Boolean estado;

}
