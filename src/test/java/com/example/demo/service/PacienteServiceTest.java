package com.example.demo.service;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import static org.mockito.ArgumentMatchers.any;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;

import com.example.demo.model.Medida;
import com.example.demo.model.Paciente;
import com.example.demo.repository.MedidaRepository;
import com.example.demo.repository.PacienteRepository;

@ExtendWith(MockitoExtension.class)
@DisplayName("Pruebas Unitarias del Servicio de Paciente")
class PacienteServiceTest {

    @Mock
    private PacienteRepository pacienteRepository;

    @Mock
    private MedidaRepository medidaRepository;

    @InjectMocks
    private PacienteService pacienteService;

    // Pruebas para registrar paciente

    @Test
    @DisplayName("Debe registrar un paciente nuevo correctamente")
    void testRegistrarPacienteExitoso() {
        // Arrange
        Paciente paciente = new Paciente();
        paciente.setNss("12345");
        paciente.setEmail("test@test.com");

        when(pacienteRepository.findByNss("12345")).thenReturn(null);
        when(pacienteRepository.findByEmail("test@test.com")).thenReturn(null);
        when(pacienteRepository.save(paciente)).thenReturn(paciente);

        // Act
        Paciente resultado = pacienteService.registrarPaciente(paciente);

        // Assert
        assertNotNull(resultado);
        verify(pacienteRepository).save(paciente);
    }

    @Test
    @DisplayName("Debe lanzar excepción si el NSS ya existe al registrar")
    void testRegistrarPacienteNssDuplicado() {
        // Arrange
        Paciente paciente = new Paciente();
        paciente.setNss("12345");

        when(pacienteRepository.findByNss("12345")).thenReturn(new Paciente());

        // Act & Assert
        RuntimeException ex = assertThrows(RuntimeException.class, () -> {
            pacienteService.registrarPaciente(paciente);
        });
        assertEquals("El NSS ya existe.", ex.getMessage());
        verify(pacienteRepository, never()).save(any());
    }

    @Test
    @DisplayName("Debe lanzar excepción si el Email ya existe al registrar")
    void testRegistrarPacienteEmailDuplicado() {
        // Arrange
        Paciente paciente = new Paciente();
        paciente.setNss("12345");
        paciente.setEmail("dup@test.com");

        when(pacienteRepository.findByNss("12345")).thenReturn(null);
        when(pacienteRepository.findByEmail("dup@test.com")).thenReturn(new Paciente());

        // Act & Assert
        RuntimeException ex = assertThrows(RuntimeException.class, () -> {
            pacienteService.registrarPaciente(paciente);
        });
        assertEquals("El email ya existe.", ex.getMessage());
    }

    // Pruebas para agregar medida a paciente

    @Test
    @DisplayName("Debe agregar una medida a un paciente existente")
    void testAgregarMedidaAPaciente() {
        // Arrange
        Long id = 1L;
        Paciente paciente = new Paciente();
        paciente.setId(id);
        Medida medida = new Medida();

        when(pacienteRepository.findById(id)).thenReturn(Optional.of(paciente));
        when(medidaRepository.save(medida)).thenReturn(medida);

        // Act
        Medida resultado = pacienteService.agregarMedidaAPaciente(id, medida);

        // Assert
        assertNotNull(resultado);
        assertEquals(paciente, medida.getUsuario());
        verify(medidaRepository).save(medida);
    }

    @Test
    @DisplayName("Debe fallar al agregar medida si el paciente no existe")
    void testAgregarMedidaPacienteNoEncontrado() {
        // Arrange
        Long id = 99L;
        when(pacienteRepository.findById(id)).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(RuntimeException.class, () -> {
            pacienteService.agregarMedidaAPaciente(id, new Medida());
        });
    }

    // Pruebas para listar, obtener, actualizar y eliminar pacientes

    @Test
    @DisplayName("Debe listar todos los pacientes")
    void testListarTodos() {
        when(pacienteRepository.findAll()).thenReturn(Arrays.asList(new Paciente(), new Paciente()));
        List<Paciente> lista = pacienteService.listarTodos();
        assertEquals(2, lista.size());
    }

    @Test
    @DisplayName("Debe obtener paciente por ID")
    void testObtenerPorId() {
        Long id = 1L;
        when(pacienteRepository.findById(id)).thenReturn(Optional.of(new Paciente()));
        Optional<Paciente> resultado = pacienteService.obtenerPorId(id);
        assertTrue(resultado.isPresent());
    }

    @Test
    @DisplayName("Debe actualizar un paciente existente")
    void testActualizarPaciente() {
        // Arrange
        Long id = 1L;
        Paciente existente = new Paciente();
        existente.setId(id);
        existente.setNombre("Viejo");

        Paciente nuevosDatos = new Paciente();
        nuevosDatos.setNombre("Nuevo");
        nuevosDatos.setNss("999");

        when(pacienteRepository.findById(id)).thenReturn(Optional.of(existente));
        when(pacienteRepository.save(any(Paciente.class))).thenAnswer(i -> i.getArguments()[0]);

        // Act
        Paciente actualizado = pacienteService.actualizarPaciente(id, nuevosDatos);

        // Assert
        assertEquals("Nuevo", actualizado.getNombre());
        assertEquals("999", actualizado.getNss());
    }

    @Test
    @DisplayName("Debe fallar al actualizar si paciente no existe")
    void testActualizarPacienteNoEncontrado() {
        Long id = 1L;
        when(pacienteRepository.findById(id)).thenReturn(Optional.empty());
        
        assertThrows(RuntimeException.class, () -> {
            pacienteService.actualizarPaciente(id, new Paciente());
        });
    }

    @Test
    @DisplayName("Debe eliminar un paciente existente")
    void testEliminarPaciente() {
        Long id = 1L;
        when(pacienteRepository.existsById(id)).thenReturn(true);
        
        pacienteService.eliminarPaciente(id);
        
        verify(pacienteRepository).deleteById(id);
    }

    @Test
    @DisplayName("Debe fallar al eliminar si paciente no existe")
    void testEliminarPacienteNoEncontrado() {
        Long id = 1L;
        when(pacienteRepository.existsById(id)).thenReturn(false);

        RuntimeException ex = assertThrows(RuntimeException.class, () -> {
            pacienteService.eliminarPaciente(id);
        });
        assertEquals("No se puede eliminar. Paciente no encontrado.", ex.getMessage());
    }
}