package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class EjemploservletApplication {

	public static void main(String[] args) {
		SpringApplication.run(EjemploservletApplication.class, args);
	}
	@Bean
	public ServletRegistrationBean<MiServlet> miServletRegistration() {
	    return new ServletRegistrationBean<>(new MiServlet(), "/Ordenar");
	}



}
