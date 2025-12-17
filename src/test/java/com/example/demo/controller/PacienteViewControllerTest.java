package com.example.demo.controller;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.ui.Model;

import com.example.demo.model.Paciente;
import com.example.demo.service.PacienteService;

@ExtendWith(MockitoExtension.class)
class PacienteViewControllerTest {

    @Mock
    private PacienteService pacienteService;

    @Mock
    private Model model;

    @InjectMocks
    private PacienteViewController pacienteViewController;

    @Test
    void listarPacientes() {
        List<Paciente> lista = new ArrayList<>();
        when(pacienteService.listarTodos()).thenReturn(lista);

        String vista = pacienteViewController.listarPacientes(model);

        assertEquals("pacientes_view", vista);
        verify(model).addAttribute("listaPacientes", lista);
        verify(model).addAttribute(eq("nuevoPaciente"), any(Paciente.class));
    }

    @Test
    void guardarPaciente() {
        Paciente paciente = new Paciente();

        String vista = pacienteViewController.guardarPaciente(paciente);

        assertEquals("redirect:/pacientes", vista);
        verify(pacienteService).registrarPaciente(paciente);
    }
}