package com.uisrael.DulceFacil.presentacion.controladores;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.uisrael.DulceFacil.aplicacion.casosuso.entradas.IClienteUseCase;
import com.uisrael.DulceFacil.presentacion.dto.request.ClienteRequestDTO;
import com.uisrael.DulceFacil.presentacion.dto.response.ClienteResponseDTO;
import com.uisrael.DulceFacil.presentacion.mapeadores.IClienteDtoMapper;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/cliente")
public class ClienteControlador {
	
	private final IClienteUseCase clienteUseCase;
	private final IClienteDtoMapper mapper;
	
	public ClienteControlador(IClienteUseCase clienteUseCase, IClienteDtoMapper mapper) {
	
		this.clienteUseCase = clienteUseCase;
		this.mapper = mapper;
	}
	
	@GetMapping
	public List<ClienteResponseDTO> listar(){
		return clienteUseCase.listar().stream().map(mapper::toResponseDto).toList();
		
	}
	@PostMapping
	@ResponseStatus(value = HttpStatus.CREATED)
	public ClienteResponseDTO crear(@Valid @RequestBody ClienteRequestDTO request) {
		return mapper.toResponseDto(clienteUseCase.crear(mapper.toDomain(request)));

		}
	
	
	}