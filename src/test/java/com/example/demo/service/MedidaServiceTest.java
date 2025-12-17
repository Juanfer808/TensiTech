package com.example.demo.service;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import static org.mockito.ArgumentMatchers.any;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;

import com.example.demo.model.Medida;
import com.example.demo.repository.MedidaRepository;

@ExtendWith(MockitoExtension.class)
@DisplayName("Pruebas Unitarias del Servicio de Medida")
class MedidaServiceTest {

    @Mock
    private MedidaRepository repository;

    @InjectMocks
    private MedidaService medidaService;

    @Test
    @DisplayName("Debe guardar una medida correctamente")
    void testGuardarMedida() {
        // Arrange
        Medida medidaInput = new Medida();
        medidaInput.setValorSistolico(120);
        
        Medida medidaGuardada = new Medida();
        medidaGuardada.setId(1L);
        medidaGuardada.setValorSistolico(120);

        when(repository.save(any(Medida.class))).thenReturn(medidaGuardada);

        // Act
        Medida resultado = medidaService.guardarMedida(medidaInput);

        // Assert
        assertNotNull(resultado);
        assertEquals(1L, resultado.getId());
        assertEquals(120, resultado.getValorSistolico());
        
        // Verificacion
        verify(repository, times(1)).save(medidaInput);
    }

    @Test
    @DisplayName("Debe listar todas las medidas")
    void testListarTodas() {
        // Arrange
        List<Medida> listaSimulada = Arrays.asList(new Medida(), new Medida());
        when(repository.findAll()).thenReturn(listaSimulada);

        // Act
        List<Medida> resultado = medidaService.listarTodas();

        // Assert
        assertNotNull(resultado);
        assertEquals(2, resultado.size());
        verify(repository, times(1)).findAll();
    }

    @Test
    @DisplayName("Debe obtener una medida por su ID")
    void testObtenerPorId() {
        // Arrange
        Long id = 5L;
        Medida medidaSimulada = new Medida();
        medidaSimulada.setId(id);
        
        when(repository.findById(id)).thenReturn(Optional.of(medidaSimulada));

        // Act
        Optional<Medida> resultado = medidaService.obtenerPorId(id);

        // Assert
        assertTrue(resultado.isPresent());
        assertEquals(id, resultado.get().getId());
        verify(repository, times(1)).findById(id);
    }

    @Test
    @DisplayName("Debe eliminar una medida por su ID")
    void testEliminarMedida() {
        // Arrange
        Long id = 10L;
        doNothing().when(repository).deleteById(id);

        // Act
        medidaService.eliminarMedida(id);

        // Assert
        verify(repository, times(1)).deleteById(id);
    }
}