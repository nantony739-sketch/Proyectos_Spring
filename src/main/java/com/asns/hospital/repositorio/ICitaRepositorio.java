package com.asns.hospital.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;
import com.asns.hospital.modelo.entidad.Cita;

public interface ICitaRepositorio extends JpaRepository<Cita, Integer> {
}