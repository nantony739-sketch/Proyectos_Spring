package com.asns.hospital.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;
import com.asns.hospital.modelo.entidad.Departamento;

public interface IDepartamentoRepositorio extends JpaRepository<Departamento, Integer> {
}