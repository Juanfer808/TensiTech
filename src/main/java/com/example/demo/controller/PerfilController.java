package com.example.demo.controller;

import com.example.demo.model.Paciente;
import com.example.demo.model.Usuario;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PerfilController {

    @GetMapping("/perfil")
    public String verPerfil(Model model, HttpSession session) {
        Object usuarioSesion = session.getAttribute("usuarioLogueado");

        if (usuarioSesion == null) {
            return "redirect:/";
        }

        Usuario usuario = (Usuario) usuarioSesion;
        model.addAttribute("usuario", usuario);

        // Determinamos si es paciente para mostrar datos extra
        if (usuario instanceof Paciente) {
            model.addAttribute("esPaciente", true);
            model.addAttribute("datosPaciente", (Paciente) usuario);
        } else {
            model.addAttribute("esPaciente", false);
        }

        return "perfil";
    }
}