package com.municipalidad.service_actividad.controller;

import com.municipalidad.service_actividad.client.dto.ApiResponse;
import com.municipalidad.service_actividad.model.Actividad;
import com.municipalidad.service_actividad.service.ActividadService;
import com.municipalidad.service_actividad.config.JwtTokenUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Optional;
import java.util.List;
import org.springframework.http.HttpStatus;

@RestController
@RequestMapping("/api/actividades")
public class ActividadController {

    @Autowired
    private ActividadService actividadService;

    @Autowired
    private JwtTokenUtil jwtTokenUtil;

    private boolean esSupervisor(String token) {
        String role = jwtTokenUtil.getRoleFromToken(token);
        return "SUPERVISOR".equalsIgnoreCase(role);
    }

    private boolean esTrabajador(String token) {
        String role = jwtTokenUtil.getRoleFromToken(token);
        return "TRABAJADOR".equalsIgnoreCase(role);
    }

    @GetMapping
    public ResponseEntity<ApiResponse> listarActividades(@RequestHeader("Authorization") String token) {
        token = token.substring(7);
        if (!esSupervisor(token)) {
            ApiResponse error = new ApiResponse(HttpStatus.FORBIDDEN, "Solo los supervisores pueden listar actividades", null);
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(error);
        }

        List<Actividad> actividades = actividadService.findAll();
        ApiResponse response = new ApiResponse(HttpStatus.OK, "Listado de actividades obtenido correctamente", actividades);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse> obtenerPorId(@RequestHeader("Authorization") String token, @PathVariable Integer id) {
        token = token.substring(7);
        if (!esSupervisor(token)) {
            ApiResponse error = new ApiResponse(HttpStatus.FORBIDDEN, "Solo los supervisores pueden buscar actividades", null);
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(error);
        }

        Optional<Actividad> actividad = actividadService.findById(id);
        if (actividad.isEmpty()) {
            throw new IllegalArgumentException("Actividad no encontrada con ID: " + id);
        }

        ApiResponse response = new ApiResponse(HttpStatus.OK, "Actividad encontrada", actividad.get());
        return ResponseEntity.ok(response);
    }

    @PostMapping
    public ResponseEntity<ApiResponse> crearActividad(@RequestHeader("Authorization") String token, @RequestBody Actividad actividad) {
        token = token.substring(7);

        if (!esTrabajador(token)) {
            ApiResponse error = new ApiResponse(HttpStatus.FORBIDDEN, "Solo los trabajadores pueden registrar actividades", null);
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(error);
        }

        Actividad creada = actividadService.save(actividad);
        ApiResponse response = new ApiResponse(HttpStatus.CREATED, "Actividad creada correctamente", creada);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse> actualizarActividad(@RequestHeader("Authorization") String token,
                                                           @PathVariable Integer id,
                                                           @RequestBody Actividad actividad) {
        token = token.substring(7);
        if (!esSupervisor(token)) {
            ApiResponse error = new ApiResponse(HttpStatus.FORBIDDEN, "Solo los supervisores pueden actualizar actividades", null);
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(error);
        }

        Optional<Actividad> updated = actividadService.update(id, actividad);
        if (updated.isEmpty()) {
            throw new IllegalArgumentException("No se encontró la actividad a actualizar con ID: " + id);
        }

        ApiResponse response = new ApiResponse(HttpStatus.OK, "Actividad actualizada correctamente", updated.get());
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse> eliminarActividad(@RequestHeader("Authorization") String token,
                                                         @PathVariable Integer id) {
        token = token.substring(7);
        if (!esSupervisor(token)) {
            ApiResponse error = new ApiResponse(HttpStatus.FORBIDDEN, "Solo los supervisores pueden eliminar actividades", null);
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(error);
        }

        actividadService.delete(id);
        ApiResponse response = new ApiResponse(HttpStatus.OK, "Actividad eliminada correctamente", null);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/mias")
    public ResponseEntity<ApiResponse> misActividades(@RequestHeader("Authorization") String token) {
        token = token.substring(7);

        if (!esTrabajador(token)) {
            ApiResponse error = new ApiResponse(HttpStatus.FORBIDDEN, "Solo los trabajadores pueden ver sus actividades", null);
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(error);
        }

        String username = jwtTokenUtil.getUsernameFromToken(token);
        List<Actividad> actividades = actividadService.findByUsername(username);

        ApiResponse response = new ApiResponse(HttpStatus.OK, "Actividades del trabajador obtenidas correctamente", actividades);
        return ResponseEntity.ok(response);
    }
}
