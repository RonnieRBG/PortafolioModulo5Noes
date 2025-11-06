package com.skillnest.web.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.skillnest.web.models.Autor;
import com.skillnest.web.models.Libro;
import com.skillnest.web.repositories.AutorRepository;
import com.skillnest.web.repositories.LibroRepository;
import com.skillnest.web.repositories.LibroDao;

@Service
public class LibroServiceJpa{
	
	 //recuperar libro
	//Libro libro = LibroRepository.findById(1L).orElse(null);
	@Autowired
	private AutorRepository autorRepository;
	
	@Autowired 
	private LibroRepository libroRepository;
	
	public Autor guardarAutor (Autor autor) {
		return autorRepository.save(autor);
	}
	
	public void guardarLibroConAutor(Long idAutor, String titulo, Long anioPublicacion) {
        Autor autor = autorRepository.findById(idAutor)
            .orElseThrow(() -> new RuntimeException("Autor no encontrado"));

        Libro libro = new Libro();
        libro.setTitulo(titulo);
        libro.setAnioPublicacion(anioPublicacion);
        libro.setAutor(autor);

      
        libroRepository.save(libro);
}
        public List<Libro> listarTodos() {
            return libroRepository.findAll();
        }
        
        public void eliminarLibro(Long id) {
            libroRepository.deleteById(id);
        }
        
        public void actualizarAutor (long id, String nuevoNombre) {
        Autor autor = autorRepository.findById(1L).orElse(null);
        if (autor != null) {
            autor.setNombre("Nuevo Nombre");
            autorRepository.save(autor); 
        }
        
        }
        
        @Transactional
        public void registrarAutorYLibro(String nombreAutor, String titulo, int anioPublicacion) {
            Autor autor = new Autor();
            autor.setNombre(nombreAutor);
            autorRepository.save(autor);

            if (titulo == null || titulo.trim().isEmpty()) {
                throw new IllegalArgumentException("El título no puede estar vacío");
            }

            if (anioPublicacion < 1500 || anioPublicacion > 2025) {
                throw new IllegalArgumentException("El año de publicación no es válido");
            }


            Libro libro = new Libro();
            libro.setTitulo(titulo);
            libro.setAnioPublicacion(anioPublicacion);
            libro.setAutor(autor);

            libroRepository.save(libro);
	
} }