package com.asns.hospital.servicio.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.asns.hospital.modelo.entidad.Departamento;
import com.asns.hospital.repositorio.IDepartamentoRepositorio;
import com.asns.hospital.servicio.IDepartamentoServicio;

@Service
public class DepartamentoServicioImpl implements IDepartamentoServicio {

	@Autowired
	public IDepartamentoRepositorio repositorioDepartamento;

	@Override
	public Departamento insertarDepartamento(Departamento nuevoDepartamento) {
		// TODO Auto-generated method stub
		return repositorioDepartamento.save(nuevoDepartamento);
	}

	@Override
	public Departamento editarDepartamento(int idDepartamento) {
		// TODO Auto-generated method stub
		return repositorioDepartamento.findById(idDepartamento).get();
	}

	@Override
	public void eliminarDepartamento(int idDepartamento) {
		// TODO Auto-generated method stub
		repositorioDepartamento.delete(editarDepartamento(idDepartamento));
	}

	@Override
	public List<Departamento> listarDepartamento() {
		// TODO Auto-generated method stub
		return repositorioDepartamento.findAll();
	}

}