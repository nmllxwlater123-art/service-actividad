package com.municipalidad.service_actividad;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;


@SpringBootApplication
@EnableFeignClients
public class ServiceActividadApplication {

	public static void main(String[] args) {
		SpringApplication.run(ServiceActividadApplication.class, args);
	}

}
