package com.asns.hospital.servicio.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.asns.hospital.modelo.entidad.Medico;
import com.asns.hospital.repositorio.IMedicoRepositorio;
import com.asns.hospital.servicio.IMedicoServicio;

@Service
public class MedicoServicioImpl implements IMedicoServicio {

	@Autowired
	public IMedicoRepositorio repositorioMedico;

	@Override
	public Medico insertarMedico(Medico nuevoMedico) {
		// TODO Auto-generated method stub
		return repositorioMedico.save(nuevoMedico);
	}

	@Override
	public Medico editarMedico(int idMedico) {
		// TODO Auto-generated method stub
		return repositorioMedico.findById(idMedico).get();
	}

	@Override
	public void eliminarMedico(int idMedico) {
		// TODO Auto-generated method stub
		repositorioMedico.delete(editarMedico(idMedico));
	}

	@Override
	public List<Medico> listarMedico() {
		// TODO Auto-generated method stub
		return repositorioMedico.findAll();
	}

}