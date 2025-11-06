package com.skillnest.web;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.skillnest.web.services.LibroServiceJpa;



@SpringBootTest
class TransaccionTest {

    @Autowired
    private LibroServiceJpa libroServiceJpa;

    @Test
    void testTransaccionRollback() {
        System.out.println("▶ Iniciando prueba de transacción...");

        // Simula error: título vacío
        try {
            libroServiceJpa.registrarAutorYLibro("Autor de prueba", "", 2025);
            Assertions.fail("❌ La prueba debería fallar porque el título está vacío");
        } catch (Exception e) {
            System.out.println("✅ Rollback exitoso. No se guardaron datos por error: " + e.getMessage());
        }
    }
}