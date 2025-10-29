package com.municipalidad.service_actividad.client;

import com.municipalidad.service_actividad.client.dto.TrabajadorResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "service-trabajador", url = "http://localhost:8083/api/trabajadores")
public interface TrabajadorClient {

    @GetMapping("/usuario/{idUsuario}")
    TrabajadorResponse getByUsuario(@PathVariable("idUsuario") Integer idUsuario);
}
