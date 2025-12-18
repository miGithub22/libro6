package com.curso.applibros.infrastructure.adapter.out.persistencia;

import org.springframework.data.jpa.repository.JpaRepository;

import com.curso.applibros.infrastructure.adapter.out.persistencia.entity.LibroEntity;

public interface JpaLibroRepository extends JpaRepository<LibroEntity, Integer> {

}
