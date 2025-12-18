package com.curso.applibros.application.service;

import java.util.List;

import com.curso.applibros.application.port.in.LibroInputPort;
import com.curso.applibros.application.port.out.LibroRepositoryPort;
import com.curso.applibros.domain.model.Libro;

//HE quitado @Service para no usar anotaciones en la capa de aplicación

// Tenemos que crear un fichero de configuración (en infrastructure.configuration) en el que registramos los servicios
// como beans de Spring para inyección de dependencias

public class LibroService implements LibroInputPort {
	private final LibroRepositoryPort repository;	
	
	public LibroService(LibroRepositoryPort repository) {
		this.repository = repository;
	}

	@Override
	public List<Libro> getAll() {
		return repository.findAll();
	}

	@Override
	public Libro getByIsbn(int isbn) {
		return repository.findByIsbn(isbn);
	}

	@Override
	public void create(Libro libro) {
		repository.create(libro);
	}

	@Override
	public void update(Libro libro) {
		repository.save(libro);

	}

	@Override
	public List<Libro> delete(int isbn) {
		return repository.deleteByIsbn(isbn);
	}

}
