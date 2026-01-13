package com.uisrael.DulceFacil.infraestructura.configuracion;

import org.springframework.context.annotation.Bean;

import org.springframework.context.annotation.Configuration;

import com.uisrael.DulceFacil.aplicacion.casosuso.entradas.IClienteUseCase;
import com.uisrael.DulceFacil.aplicacion.casosuso.entradas.IEntregaUseCase;
import com.uisrael.DulceFacil.aplicacion.casosuso.impl.ClienteUseCaseImpl;
import com.uisrael.DulceFacil.aplicacion.casosuso.impl.EntregaUseCaseImpl;
import com.uisrael.DulceFacil.dominio.repositorios.IClienteRepositorio;
import com.uisrael.DulceFacil.dominio.repositorios.IEntregaRepositorio;
import com.uisrael.DulceFacil.infraestructura.persistencia.adaptadores.ClienteRepositorioImpl;
import com.uisrael.DulceFacil.infraestructura.persistencia.adaptadores.EntregaRepositorioImpl;
import com.uisrael.DulceFacil.infraestructura.persistencia.mapeadores.IClienteJpaMapper;
import com.uisrael.DulceFacil.infraestructura.persistencia.mapeadores.IEntregaJpaMapper;
import com.uisrael.DulceFacil.infraestructura.repositorio.IClienteJpaRepositorio;
import com.uisrael.DulceFacil.infraestructura.repositorio.IEntregaJpaRepositorio;


@Configuration
public class ConfiguracionGeneral {
	
	@Bean
	IClienteUseCase clienteUseCase(IClienteRepositorio repositorio) {
		return new ClienteUseCaseImpl(repositorio);
	}

	@Bean
	IEntregaUseCase entregaUseCase(IEntregaRepositorio repositorio) {
		return new EntregaUseCaseImpl(repositorio);
	}
	@Bean
	IClienteRepositorio clienteRepositorio(IClienteJpaRepositorio jpaRepositorio, IClienteJpaMapper mapper) {
		return new ClienteRepositorioImpl(jpaRepositorio, mapper);
	}
	
	@Bean
	IEntregaRepositorio entregaRepositorio(IEntregaJpaRepositorio jpaRepositorio, IEntregaJpaMapper mapper) {
		return new EntregaRepositorioImpl(jpaRepositorio, mapper);
		
	}
}
	
	
