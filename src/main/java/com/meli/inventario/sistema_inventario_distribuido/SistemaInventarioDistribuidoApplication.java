package com.meli.inventario.sistema_inventario_distribuido;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class SistemaInventarioDistribuidoApplication {

	public static void main(String[] args) {
		SpringApplication.run(SistemaInventarioDistribuidoApplication.class, args);
	}

}
