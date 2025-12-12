package com.example.demo.controller;

import com.example.demo.model.Paciente;
import com.example.demo.service.PacienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/pacientes")
public class PacienteViewController {

    @Autowired
    private PacienteService pacienteService;

    // Mostrar la página de pacientes
    @GetMapping
    public String listarPacientes(Model model) {
        model.addAttribute("listaPacientes", pacienteService.listarTodos());
        model.addAttribute("nuevoPaciente", new Paciente());
        return "pacientes_view"; 
    }

    // Guardar un nuevo paciente desde el formulario
    @PostMapping
    public String guardarPaciente(@ModelAttribute Paciente paciente) {
        pacienteService.registrarPaciente(paciente);
        return "redirect:/pacientes";
    }
}