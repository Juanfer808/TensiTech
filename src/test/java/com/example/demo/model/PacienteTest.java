package com.example.demo.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;


@DisplayName("Pruebas Unitarias de la Entidad Paciente")
class PacienteTest {

    @Test
    @DisplayName("Debe establecer y obtener correctamente los campos propios de Paciente (Getters/Setters)")
    void testPropiedadesPaciente() {
        // Arrange
        String nss = "1234567890";
        String ciudad = "Málaga";
        String pais = "España";

        // Act
        Paciente paciente = new Paciente();
        paciente.setNss(nss);
        paciente.setCiudad(ciudad);
        paciente.setPais(pais);

        // Assert
        assertEquals(nss, paciente.getNss(), "El NSS no coincide");
        assertEquals(ciudad, paciente.getCiudad(), "La ciudad no coincide");
        assertEquals(pais, paciente.getPais(), "El país no coincide");
    }

    @Test
    @DisplayName("Debe confirmar que Paciente es una instancia de Usuario (Herencia)")
    void testHerenciaUsuario() {
       
        Paciente paciente = new Paciente();
        
        assertTrue(paciente instanceof Usuario, "Paciente debería ser una instancia de Usuario");
        
    }

    @Test
    @DisplayName("Debe manejar valores nulos en sus propiedades")
    void testManejoDeNulos() {
        // Arrange
        Paciente paciente = new Paciente();

        // Act
        paciente.setNss(null);
        paciente.setCiudad(null);
        paciente.setPais(null);

        // Assert
        assertNull(paciente.getNss(), "El NSS debería ser nulo");
        assertNull(paciente.getCiudad(), "La ciudad debería ser nula");
        assertNull(paciente.getPais(), "El país debería ser nulo");
    }
    
    @Test
    @DisplayName("Debe instanciar correctamente con el constructor vacío")
    void testConstructorVacio() {
        // Act
        Paciente paciente = new Paciente();
        
        // Assert
        assertNotNull(paciente, "El objeto paciente no debe ser nulo tras instanciarlo");
    }
}