package com.uisrael.DulceFacil.presentacion.controladores;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.uisrael.DulceFacil.aplicacion.casosuso.entradas.IEntregaUseCase;
import com.uisrael.DulceFacil.presentacion.dto.request.EntregaRequestDTO;
import com.uisrael.DulceFacil.presentacion.dto.response.EntregaResponseDTO;
import com.uisrael.DulceFacil.presentacion.mapeadores.IEntregaDtoMapper;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/entrega")
public class EntregaControlador {
	
	private final IEntregaUseCase entregaUseCase;
	private final IEntregaDtoMapper mapper;
	
	public EntregaControlador(IEntregaUseCase entregaUseCase, IEntregaDtoMapper mapper) {
	
		this.entregaUseCase = entregaUseCase;
		this.mapper = mapper;
	}
	
	@GetMapping
	public List<EntregaResponseDTO> listar(){
		return entregaUseCase.listar().stream().map(mapper:: toResponseDto).toList();
		
	}
	@PostMapping
	@ResponseStatus(value = HttpStatus.CREATED)
	public EntregaResponseDTO crear(@Valid @RequestBody EntregaRequestDTO request) {
		return mapper.toResponseDto(entregaUseCase.crear(mapper.toDomain(request)));

		}
	
	
	}