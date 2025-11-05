package com.skillnest.web.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.skillnest.web.models.Libro;
import com.skillnest.web.repositories.LibroDao;

@Service
public class LibroServiceJdbc {
	
	@Autowired
	private LibroDao libroDao;
	
	public List<Libro> listarLibros( ){
		return libroDao.obtenerTodos();
	}
	
	public void registarLibro (Libro libro) {
		libroDao.insertar(libro);
		
	}
	
	public void eliminarLibro (Long id) {
		libroDao.eliminar(id);
	}
	
	public void consultarPorAnio (Long anioPublicacion ) {
		libroDao.obtenerPorAnio(anioPublicacion);
				
	}
	
	public void actualizarTitulo (Libro libro) {
		libroDao.actualizar(libro);
	}

}
