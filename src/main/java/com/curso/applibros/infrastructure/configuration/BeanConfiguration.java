package com.curso.applibros.infrastructure.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

import com.curso.applibros.application.port.out.LibroRepositoryPort;
import com.curso.applibros.application.service.LibroService;

@Configuration
@ComponentScan(basePackages = "com.curso.applibros")
public class BeanConfiguration {
	
    @Bean
   LibroService libroService(final LibroRepositoryPort libroRepository) {
        return new LibroService(libroRepository);
    }

}
