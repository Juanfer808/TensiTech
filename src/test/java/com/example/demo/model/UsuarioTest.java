package com.example.demo.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;


@DisplayName("Pruebas Unitarias de la Entidad Usuario")
class UsuarioTest {

    @Test
    @DisplayName("Debe establecer y obtener correctamente los campos básicos (Getters/Setters)")
    void testPropiedadesBasicas() {
        // Arrange
        Usuario usuario = new Usuario();
        Long id = 1L;
        String email = "usuario@test.com";
        String nombre = "Usuario Test";
        String pass = "123456";
        LocalDate nacimiento = LocalDate.of(1990, 1, 1);

        // Act
        usuario.setId(id);
        usuario.setEmail(email);
        usuario.setNombre(nombre);
        usuario.setContraseña(pass);
        usuario.setFechaNacimiento(nacimiento);

        // Assert
        assertEquals(id, usuario.getId(), "El ID no coincide");
        assertEquals(email, usuario.getEmail(), "El email no coincide");
        assertEquals(nombre, usuario.getNombre(), "El nombre no coincide");
        assertEquals(pass, usuario.getContraseña(), "La contraseña no coincide");
        assertEquals(nacimiento, usuario.getFechaNacimiento(), "La fecha de nacimiento no coincide");
    }

    @Test
    @DisplayName("Debe gestionar correctamente la lista de medidas")
    void testListaMedidas() {
        // Arrange
        Usuario usuario = new Usuario();
        List<Medida> listaMedidas = new ArrayList<>();
        Medida medida = new Medida();
        listaMedidas.add(medida);

        // Act
        usuario.setMedidas(listaMedidas);

        // Assert
        assertNotNull(usuario.getMedidas(), "La lista de medidas no debería ser nula");
        assertFalse(usuario.getMedidas().isEmpty(), "La lista de medidas debería tener elementos");
        assertEquals(1, usuario.getMedidas().size(), "El tamaño de la lista de medidas es incorrecto");
        assertEquals(medida, usuario.getMedidas().get(0), "La medida recuperada no es la misma que se guardó");
    }

    @Test
    @DisplayName("Debe manejar valores nulos sin lanzar excepción")
    void testManejoDeNulos() {
        // Arrange
        Usuario usuario = new Usuario();

        // Act
        usuario.setNombre(null);
        usuario.setEmail(null);
        usuario.setMedidas(null);

        // Assert
        assertNull(usuario.getNombre());
        assertNull(usuario.getEmail());
        assertNull(usuario.getMedidas());
    }

    @Test
    @DisplayName("Debe instanciar correctamente con el constructor vacío")
    void testConstructorVacio() {
        // Act
        Usuario usuario = new Usuario();
        
        // Assert
        assertNotNull(usuario);
        assertNull(usuario.getId());
    }
}