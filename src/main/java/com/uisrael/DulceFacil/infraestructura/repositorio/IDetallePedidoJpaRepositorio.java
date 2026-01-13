package com.uisrael.DulceFacil.infraestructura.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;

import com.uisrael.DulceFacil.infraestructura.persistencia.jpa.DetallePedidoJpa;

public interface IDetallePedidoJpaRepositorio extends JpaRepository<DetallePedidoJpa, Integer>{

}
