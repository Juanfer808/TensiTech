package com.example.demo;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import static org.mockito.ArgumentMatchers.any;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;

import com.example.demo.model.Medida;
import com.example.demo.model.Paciente;
import com.example.demo.repository.MedidaRepository;
import com.example.demo.repository.PacienteRepository;

@ExtendWith(MockitoExtension.class)
@DisplayName("Pruebas Unitarias del DataLoader")
class DataLoaderTest {

    @Mock
    private PacienteRepository pacienteRepository;

    @Mock
    private MedidaRepository medidaRepository;

    @InjectMocks
    private DataLoader dataLoader;

    @Test
    @DisplayName("Debe cargar datos iniciales si la BD está vacía")
    void testRunCargaDatos() throws Exception {
        // Arrange
        when(pacienteRepository.count()).thenReturn(0L);

        // Act
        dataLoader.run();

        // Assert
        verify(pacienteRepository, times(1)).save(any(Paciente.class));
        
        // Verificacion
        verify(medidaRepository, times(1)).save(any(Medida.class));
    }

    @Test
    @DisplayName("No debe cargar datos si la BD ya tiene registros")
    void testRunNoCargaDatosSiExisten() throws Exception {
        // Arrange
        when(pacienteRepository.count()).thenReturn(5L);

        // Act
        dataLoader.run();

        // Assert
        verify(pacienteRepository, never()).save(any(Paciente.class));
        verify(medidaRepository, never()).save(any(Medida.class));
    }
}