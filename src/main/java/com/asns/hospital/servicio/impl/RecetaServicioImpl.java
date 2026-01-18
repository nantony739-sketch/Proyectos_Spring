package com.asns.hospital.servicio.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.asns.hospital.modelo.entidad.Receta;
import com.asns.hospital.repositorio.IRecetaRepositorio;
import com.asns.hospital.servicio.IRecetaServicio;

@Service
public class RecetaServicioImpl implements IRecetaServicio {

	@Autowired
	public IRecetaRepositorio repositorioReceta;

	@Override
	public Receta insertarReceta(Receta nuevaReceta) {
		// TODO Auto-generated method stub
		return repositorioReceta.save(nuevaReceta);
	}

	@Override
	public Receta editarReceta(int idReceta) {
		// TODO Auto-generated method stub
		return repositorioReceta.findById(idReceta).get();
	}

	@Override
	public void eliminarReceta(int idReceta) {
		// TODO Auto-generated method stub
		repositorioReceta.delete(editarReceta(idReceta));
	}

	@Override
	public List<Receta> listarReceta() {
		// TODO Auto-generated method stub
		return repositorioReceta.findAll();
	}

}
