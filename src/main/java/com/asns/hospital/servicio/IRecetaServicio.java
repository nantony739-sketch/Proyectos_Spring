package com.asns.hospital.servicio;

import java.util.List;
import com.asns.hospital.modelo.entidad.Receta;

public interface IRecetaServicio {

	public Receta insertarReceta(Receta nuevaReceta);
	public Receta editarReceta(int idReceta);
	public void eliminarReceta(int idReceta);
	public List<Receta> listarReceta();
}