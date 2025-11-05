package com.skillnest.web.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.skillnest.web.models.Autor;


public interface AutorRepository  extends JpaRepository <Autor, Long>{

}