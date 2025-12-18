package com.curso.applibros.infrastructure.adapter.out.persistencia;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import com.curso.applibros.application.port.out.LibroRepositoryPort;
import com.curso.applibros.domain.model.Libro;
import com.curso.applibros.infrastructure.adapter.out.persistencia.entity.LibroEntity;

@Component
@Profile("jpa")
public class JpaLibroRepositoryAdapter implements LibroRepositoryPort {

	private final JpaLibroRepository jpa;
	
	public JpaLibroRepositoryAdapter(JpaLibroRepository jpa) {
		this.jpa = jpa;
	}

	private LibroEntity toEntity(Libro l) {
		return new LibroEntity(l.getIsbn(), l.getTitulo(), l.getTematica());
	}
	
	private Libro toDomain(LibroEntity e) {
		return new Libro(e.getIsbn(), e.getTitulo(), e.getTematica());
	}
	
	
	@Override
	public List<Libro> findAll() {
		return jpa.findAll().stream()
				.map(this::toDomain)
				.collect(Collectors.toList());
	}

	@Override
	public Libro findByIsbn(int isbn) {
		return jpa.findById(isbn)
		       .map(e->toDomain(e))
		       .orElse(null);
	}

	@Override
	public void create(Libro libro) {
		jpa.save(toEntity(libro));
	}

	@Override
	public void save(Libro libro) {
		jpa.save(toEntity(libro));
	}

	@Override
	public List<Libro> deleteByIsbn(int isbn) {
		jpa.deleteById(isbn);
		return jpa.findAll().stream()
				.map(this::toDomain)
				.collect(Collectors.toList());
	}

}
