package com.example.demo.controller;

import java.util.Arrays;
import java.util.Optional;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.when;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.example.demo.model.Paciente;
import com.example.demo.service.PacienteService;
import com.fasterxml.jackson.databind.ObjectMapper;

@WebMvcTest(PacienteController.class)
class PacienteControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private PacienteService pacienteService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    @DisplayName("POST /api/pacientes - Debe crear un paciente y retornar 201 Created")
    void testCrearPaciente() throws Exception {
        Paciente input = new Paciente();
        input.setNombre("Nuevo Paciente");
        
        Paciente output = new Paciente();
        output.setId(1L);
        output.setNombre("Nuevo Paciente");

        when(pacienteService.registrarPaciente(any(Paciente.class))).thenReturn(output);

        mockMvc.perform(post("/api/pacientes")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(input)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.nombre").value("Nuevo Paciente"));
    }

    @Test
    @DisplayName("GET /api/pacientes - Debe retornar lista de pacientes")
    void testObtenerTodos() throws Exception {
        when(pacienteService.listarTodos()).thenReturn(Arrays.asList(new Paciente(), new Paciente()));

        mockMvc.perform(get("/api/pacientes"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2));
    }

    @Test
    @DisplayName("GET /api/pacientes/{id} - Debe retornar paciente si existe")
    void testObtenerPorId_Existe() throws Exception {
        Long id = 1L;
        Paciente p = new Paciente();
        p.setId(id);
        when(pacienteService.obtenerPorId(id)).thenReturn(Optional.of(p));

        mockMvc.perform(get("/api/pacientes/{id}", id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(id));
    }

    @Test
    @DisplayName("GET /api/pacientes/{id} - Debe retornar 404 si no existe")
    void testObtenerPorId_NoExiste() throws Exception {
        when(pacienteService.obtenerPorId(99L)).thenReturn(Optional.empty());

        mockMvc.perform(get("/api/pacientes/99"))
                .andExpect(status().isNotFound());
    }

    @Test
    @DisplayName("PUT /api/pacientes/{id} - Debe actualizar y retornar 200 OK")
    void testActualizar_Exito() throws Exception {
        Long id = 1L;
        Paciente input = new Paciente();
        input.setNombre("Nombre Editado");

        Paciente output = new Paciente();
        output.setId(id);
        output.setNombre("Nombre Editado");

        when(pacienteService.actualizarPaciente(eq(id), any(Paciente.class))).thenReturn(output);

        mockMvc.perform(put("/api/pacientes/{id}", id)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(input)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nombre").value("Nombre Editado"));
    }

    @Test
    @DisplayName("PUT /api/pacientes/{id} - Debe retornar 404 si falla actualización")
    void testActualizar_Fallo() throws Exception {
        Long id = 1L;
        when(pacienteService.actualizarPaciente(eq(id), any(Paciente.class)))
                .thenThrow(new RuntimeException("No encontrado"));

        mockMvc.perform(put("/api/pacientes/{id}", id)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(new Paciente())))
                .andExpect(status().isNotFound());
    }

    @Test
    @DisplayName("DELETE /api/pacientes/{id} - Debe eliminar y retornar 204 No Content")
    void testEliminar_Exito() throws Exception {
        Long id = 1L;
        doNothing().when(pacienteService).eliminarPaciente(id);

        mockMvc.perform(delete("/api/pacientes/{id}", id))
                .andExpect(status().isNoContent());
    }

    @Test
    @DisplayName("DELETE /api/pacientes/{id} - Debe retornar 404 si no existe")
    void testEliminar_Fallo() throws Exception {
        Long id = 1L;
        doThrow(new RuntimeException("No encontrado")).when(pacienteService).eliminarPaciente(id);

        mockMvc.perform(delete("/api/pacientes/{id}", id))
                .andExpect(status().isNotFound());
    }
}