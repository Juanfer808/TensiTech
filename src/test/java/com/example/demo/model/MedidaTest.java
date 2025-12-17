package com.example.demo.model;

import java.time.LocalDate;
import java.time.LocalTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;


@DisplayName("Pruebas Unitarias de la Entidad Medida")
class MedidaTest {

    @Test
    @DisplayName("Debe establecer y obtener correctamente los valores de presión y fecha/hora")
    void testPropiedadesMedida() {
        // Arrange
        Medida medida = new Medida();
        Long id = 100L;
        Integer sistolica = 120;
        Integer diastolica = 80;
        LocalDate fecha = LocalDate.of(2023, 10, 5);
        LocalTime hora = LocalTime.of(14, 30);

        // Act
        medida.setId(id);
        medida.setValorSistolico(sistolica);
        medida.setValorDiastolico(diastolica);
        medida.setFecha(fecha);
        medida.setHora(hora);

        // Assert
        assertEquals(id, medida.getId(), "El ID no coincide");
        assertEquals(sistolica, medida.getValorSistolico(), "La presión sistólica no coincide");
        assertEquals(diastolica, medida.getValorDiastolico(), "La presión diastólica no coincide");
        assertEquals(fecha, medida.getFecha(), "La fecha no coincide");
        assertEquals(hora, medida.getHora(), "La hora no coincide");
    }

    @Test
    @DisplayName("Debe asociar correctamente un usuario a la medida")
    void testRelacionUsuario() {
        // Arrange
        Medida medida = new Medida();
        Usuario usuario = new Usuario();
        usuario.setId(1L);
        usuario.setNombre("Juan");

        // Act
        medida.setUsuario(usuario);

        // Assert
        assertNotNull(medida.getUsuario(), "El usuario asociado no debería ser nulo");
        assertEquals(1L, medida.getUsuario().getId(), "El ID del usuario asociado no coincide");
        assertEquals("Juan", medida.getUsuario().getNombre(), "El nombre del usuario no coincide");
    }

    @Test
    @DisplayName("Debe instanciar correctamente con el constructor vacío")
    void testConstructorVacio() {
        // Act
        Medida medida = new Medida();
        
        // Assert
        assertNotNull(medida, "La instancia de Medida no debe ser nula");
        assertNull(medida.getId(), "El ID debe ser nulo al inicio");
    }

    @Test
    @DisplayName("Debe manejar valores nulos en propiedades")
    void testValoresNulos() {
        // Arrange
        Medida medida = new Medida();

        // Act
        medida.setValorSistolico(null);
        medida.setValorDiastolico(null);
        medida.setUsuario(null);

        // Assert
        assertNull(medida.getValorSistolico());
        assertNull(medida.getValorDiastolico());
        assertNull(medida.getUsuario());
    }
}