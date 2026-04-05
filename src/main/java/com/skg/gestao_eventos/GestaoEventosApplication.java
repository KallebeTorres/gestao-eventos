package com.skg.gestao_eventos;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableScheduling
@SpringBootApplication
public class GestaoEventosApplication {

	public static void main(String[] args) {SpringApplication.run(GestaoEventosApplication.class, args);}
}
