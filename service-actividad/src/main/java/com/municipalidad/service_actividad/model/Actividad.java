package com.municipalidad.service_actividad.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import java.sql.Timestamp;
import lombok.*;

@Entity
@Table(name = "actividad")
@Data
public class Actividad {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_actividad")
    private Integer idActividad;

    private String titulo;
    private String descripcion;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "America/Lima")
    @Column(name = "fecha_registro", insertable = false, updatable = false)
    private Timestamp fechaRegistro;

    @Column(columnDefinition = "ENUM('Pendiente','En proceso','Completado','Rechazado','Aprobado') DEFAULT 'Pendiente'")
    private String estado = "Pendiente";

    @Column(name = "id_trabajador")
    private Integer idTrabajador;

    @Column(name = "id_ubicacion")
    private Integer idUbicacion;
}
