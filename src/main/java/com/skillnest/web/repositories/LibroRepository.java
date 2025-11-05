package com.skillnest.web.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.skillnest.web.models.Libro;

public interface LibroRepository  extends JpaRepository <Libro, Long>{

}