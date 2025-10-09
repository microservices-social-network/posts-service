package com.danielfrias.posts_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class PostsServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(PostsServiceApplication.class, args);
	}

}
// En minuto 37:00 del video "Load balancing con SCLBalancer" explica como instanciar multiples
// instancias de este servicio para probar el balanceo de carga.
// Para lograr esto, no debo tener la dependencia de devtools en el pom.xml