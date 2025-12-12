package com.example.demo.controller;

import com.example.demo.model.Paciente;
import com.example.demo.model.Usuario;
import com.example.demo.repository.UsuarioRepository;
import com.example.demo.service.PacienteService;

import jakarta.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class AuthController {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PacienteService pacienteService;

    // --- LOGIN ---
    @GetMapping("/")
    public String mostrarLogin() {
        return "login";
    }

    @PostMapping("/login")
    public String procesarLogin(@RequestParam String email, 
                                @RequestParam String password, 
                                HttpSession session, 
                                Model model) {
        
        Usuario usuario = usuarioRepository.findByEmail(email);

        if (usuario != null && usuario.getContraseña().equals(password)) {
            session.setAttribute("usuarioLogueado", usuario);
            return "redirect:/perfil"; 
        } else {
            model.addAttribute("error", "Credenciales incorrectas");
            return "login";
        }
    }

    // --- REGISTRO ---
    @GetMapping("/registro")
    public String mostrarRegistro(Model model) {
        model.addAttribute("nuevoPaciente", new Paciente());
        return "registro";
    }

    @PostMapping("/registro")
    public String procesarRegistro(@ModelAttribute Paciente datosFormulario) {
        
        // LÓGICA DE DECISIÓN: ¿Es Paciente o Usuario?
        
        if (datosFormulario.getNss() == null || datosFormulario.getNss().trim().isEmpty()) {
            // CASO 1: NO TIENE NSS -> Creamos un USUARIO COMÚN
            Usuario usuario = new Usuario();
            usuario.setEmail(datosFormulario.getEmail());
            usuario.setNombre(datosFormulario.getNombre());
            usuario.setContraseña(datosFormulario.getContraseña());
            usuario.setFechaNacimiento(datosFormulario.getFechaNacimiento());
            
            // Guardamos en la tabla 'usuarios'
            usuarioRepository.save(usuario);
            
        } else {
            // CASO 2: SÍ TIENE NSS -> Es un PACIENTE
            pacienteService.registrarPaciente(datosFormulario);
        }
        
        // Al terminar, volvemos al login para que entre con su cuenta nueva
        return "redirect:/"; 
    }

    // --- LOGOUT ---
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/";
    }
}