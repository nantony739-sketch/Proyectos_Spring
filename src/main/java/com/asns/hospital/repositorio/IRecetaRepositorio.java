package com.asns.hospital.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;
import com.asns.hospital.modelo.entidad.Receta;

public interface IRecetaRepositorio extends JpaRepository<Receta, Integer> {
}