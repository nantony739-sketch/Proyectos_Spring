package com.asns.hospital.servicio.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.asns.hospital.modelo.entidad.Paciente;
import com.asns.hospital.repositorio.IPacienteRepositorio;
import com.asns.hospital.servicio.IPacienteServicio;

@Service
public class PacienteServicioImpl implements IPacienteServicio {

	@Autowired
	public IPacienteRepositorio repositorioPaciente;

	@Override
	public Paciente insertarPaciente(Paciente nuevoPaciente) {
		// TODO Auto-generated method stub
		return repositorioPaciente.save(nuevoPaciente);
	}

	@Override
	public Paciente editarPaciente(int idPaciente) {
		// TODO Auto-generated method stub
		return repositorioPaciente.findById(idPaciente).get();
	}

	@Override
	public void eliminarPaciente(int idPaciente) {
		// TODO Auto-generated method stub
		repositorioPaciente.delete(editarPaciente(idPaciente));
	}

	@Override
	public List<Paciente> listarPaciente() {
		// TODO Auto-generated method stub
		return repositorioPaciente.findAll();
	}

}