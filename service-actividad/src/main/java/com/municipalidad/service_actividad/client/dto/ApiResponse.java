package com.municipalidad.service_actividad.client.dto;

import java.time.LocalDateTime;
import lombok.Data;
import org.springframework.http.HttpStatus;

@Data
public class ApiResponse {
    private LocalDateTime timestamp;
    private int status;
    private String mensaje;
    private Object data;

    public ApiResponse(HttpStatus status, String mensaje, Object data) {
        this.timestamp = LocalDateTime.now();
        this.status = status.value();
        this.mensaje = mensaje;
        this.data = data;
    }
}