package com.asns.hospital.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;
import com.asns.hospital.modelo.entidad.Paciente;

public interface IPacienteRepositorio extends JpaRepository<Paciente, Integer> {
}