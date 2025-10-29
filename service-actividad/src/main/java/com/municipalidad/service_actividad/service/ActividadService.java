package com.municipalidad.service_actividad.service;

import com.municipalidad.service_actividad.client.UsuarioClient;
import com.municipalidad.service_actividad.client.TrabajadorClient;
import com.municipalidad.service_actividad.client.dto.UsuarioResponse;
import com.municipalidad.service_actividad.client.dto.TrabajadorResponse;
import com.municipalidad.service_actividad.model.Actividad;
import com.municipalidad.service_actividad.repository.ActividadRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ActividadService {

    @Autowired
    private ActividadRepository actividadRepository;

    @Autowired
    private UsuarioClient usuarioClient;

    @Autowired
    private TrabajadorClient trabajadorClient;
    
    @PersistenceContext
    private EntityManager entityManager;

    public List<Actividad> findAll() {
        return actividadRepository.findAll();
    }

    public Optional<Actividad> findById(Integer id) {
        return actividadRepository.findById(id);
    }

    @Transactional
    public Actividad save(Actividad actividad) {
        Actividad nueva = actividadRepository.save(actividad);

        // 🔁 Forzar sincronización con la BD y refrescar el registro
        entityManager.flush();
        entityManager.refresh(nueva);

        return nueva;
    }

    public Optional<Actividad> update(Integer id, Actividad nuevaData) {
        return actividadRepository.findById(id).map(existing -> {
            existing.setTitulo(nuevaData.getTitulo());
            existing.setDescripcion(nuevaData.getDescripcion());
            existing.setEstado(nuevaData.getEstado());
            existing.setIdTrabajador(nuevaData.getIdTrabajador());
            existing.setIdUbicacion(nuevaData.getIdUbicacion());
            return actividadRepository.save(existing);
        });
    }

    public void delete(Integer id) {
        actividadRepository.deleteById(id);
    }

    public List<Actividad> findByIdTrabajador(Integer idTrabajador) {
        return actividadRepository.findByIdTrabajador(idTrabajador);
    }

    public List<Actividad> findByUsername(String username) {

        UsuarioResponse usuario = usuarioClient.getUsuarioByUsername(username);
        if (usuario == null) return List.of();

        TrabajadorResponse trabajador = trabajadorClient.getByUsuario(usuario.getIdUsuario());
        if (trabajador == null) return List.of();

        return actividadRepository.findByIdTrabajador(trabajador.getIdTrabajador());
    }
}
