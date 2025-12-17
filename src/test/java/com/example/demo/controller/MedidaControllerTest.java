package com.example.demo.controller;

import java.util.Arrays;
import java.util.Optional;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.example.demo.model.Medida;
import com.example.demo.repository.MedidaRepository;
import com.example.demo.service.PacienteService;
import com.fasterxml.jackson.databind.ObjectMapper;

@WebMvcTest(MedidaController.class)
class MedidaControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private PacienteService pacienteService;

    @MockitoBean
    private MedidaRepository medidaRepository;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    @DisplayName("POST /api/medidas/paciente/{id} - Debe crear medida asociada")
    void testCrearMedida() throws Exception {
        Long usuarioId = 1L;
        Medida input = new Medida();
        input.setValorSistolico(120);

        Medida output = new Medida();
        output.setId(10L);
        output.setValorSistolico(120);

        // Simulacion del servicio
        when(pacienteService.agregarMedidaAPaciente(eq(usuarioId), any(Medida.class))).thenReturn(output);

        mockMvc.perform(post("/api/medidas/paciente/{usuarioId}", usuarioId)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(input)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(10))
                .andExpect(jsonPath("$.valorSistolico").value(120));
    }

    @Test
    @DisplayName("GET /api/medidas/paciente/{id} - Debe obtener historial")
    void testObtenerHistorialUsuario() throws Exception {
        Long usuarioId = 1L;
        when(medidaRepository.findByUsuarioId(usuarioId)).thenReturn(Arrays.asList(new Medida(), new Medida()));

        mockMvc.perform(get("/api/medidas/paciente/{usuarioId}", usuarioId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2));
    }

    @Test
    @DisplayName("GET /api/medidas/{id} - Debe obtener por ID si existe")
    void testObtenerPorId_Existe() throws Exception {
        Long id = 5L;
        Medida m = new Medida();
        m.setId(id);
        
        when(medidaRepository.findById(id)).thenReturn(Optional.of(m));

        mockMvc.perform(get("/api/medidas/{id}", id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(id));
    }

    @Test
    @DisplayName("GET /api/medidas/{id} - Debe dar 404 si no existe")
    void testObtenerPorId_NoExiste() throws Exception {
        Long id = 99L;
        when(medidaRepository.findById(id)).thenReturn(Optional.empty());

        mockMvc.perform(get("/api/medidas/{id}", id))
                .andExpect(status().isNotFound());
    }

    @Test
    @DisplayName("DELETE /api/medidas/{id} - Debe eliminar si existe")
    void testBorrar_Existe() throws Exception {
        Long id = 5L;
        when(medidaRepository.existsById(id)).thenReturn(true);
        doNothing().when(medidaRepository).deleteById(id);

        mockMvc.perform(delete("/api/medidas/{id}", id))
                .andExpect(status().isNoContent()); // 204
    }

    @Test
    @DisplayName("DELETE /api/medidas/{id} - Debe dar 404 si no existe")
    void testBorrar_NoExiste() throws Exception {
        Long id = 99L;
        when(medidaRepository.existsById(id)).thenReturn(false);

        mockMvc.perform(delete("/api/medidas/{id}", id))
                .andExpect(status().isNotFound());
    }
}