package com.asns.hospital.servicio;

import java.util.List;
import com.asns.hospital.modelo.entidad.Medico;

public interface IMedicoServicio {

	public Medico insertarMedico(Medico nuevoMedico);
	public Medico editarMedico(int idMedico);
	public void eliminarMedico(int idMedico);
	public List<Medico> listarMedico();
}