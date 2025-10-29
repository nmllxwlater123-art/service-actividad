package com.municipalidad.service_actividad.client;

import com.municipalidad.service_actividad.client.dto.UsuarioResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "service-usuario", url = "http://localhost:8081/api/usuarios")
public interface UsuarioClient {

    @GetMapping("/buscar/{username}")
    UsuarioResponse getUsuarioByUsername(@PathVariable("username") String username);
}
