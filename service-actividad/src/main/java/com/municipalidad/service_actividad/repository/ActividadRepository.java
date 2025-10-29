package com.municipalidad.service_actividad.repository;

import com.municipalidad.service_actividad.model.Actividad;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ActividadRepository extends JpaRepository<Actividad, Integer> {

    List<Actividad> findByIdTrabajador(Integer idTrabajador);
}
