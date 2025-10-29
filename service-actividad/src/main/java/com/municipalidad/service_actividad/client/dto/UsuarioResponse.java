package com.municipalidad.service_actividad.client.dto;

import lombok.Data;

@Data
public class UsuarioResponse {

    private Integer idUsuario; 
    private String username;
    private String email;
}
