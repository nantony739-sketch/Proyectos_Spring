package com.asns.hospital.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;
import com.asns.hospital.modelo.entidad.Medico;

public interface IMedicoRepositorio extends JpaRepository<Medico, Integer> {
}