package com.asns.hospital.servicio;

import java.util.List;
import com.asns.hospital.modelo.entidad.Cita;

public interface ICitaServicio {

	public Cita insertarCita(Cita nuevaCita);
	public Cita editarCita(int idCita);
	public void eliminarCita(int idCita);
	public List<Cita> listarCita();
}