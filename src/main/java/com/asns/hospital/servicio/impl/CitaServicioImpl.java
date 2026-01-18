package com.asns.hospital.servicio.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.asns.hospital.modelo.entidad.Cita;
import com.asns.hospital.repositorio.ICitaRepositorio;
import com.asns.hospital.servicio.ICitaServicio;

@Service
public class CitaServicioImpl implements ICitaServicio {

	@Autowired
	public ICitaRepositorio repositorioCita;

	@Override
	public Cita insertarCita(Cita nuevaCita) {
		// TODO Auto-generated method stub
		return repositorioCita.save(nuevaCita);
	}

	@Override
	public Cita editarCita(int idCita) {
		// TODO Auto-generated method stub
		return repositorioCita.findById(idCita).get();
	}

	@Override
	public void eliminarCita(int idCita) {
		// TODO Auto-generated method stub
		repositorioCita.delete(editarCita(idCita));
	}

	@Override
	public List<Cita> listarCita() {
		// TODO Auto-generated method stub
		return repositorioCita.findAll();
	}

}
