package com.example.demo.controller;

import com.example.demo.model.Medida;
import com.example.demo.model.Usuario;
import com.example.demo.repository.MedidaRepository;
import com.example.demo.service.MedidaService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/medidas")
public class MedidaViewController {

    @Autowired private MedidaService medidaService;
    @Autowired private MedidaRepository medidaRepository;

    // LISTAR
    @GetMapping
    public String listarMedidas(Model model, HttpSession session) {
        return cargarVistaMedidas(model, session, new Medida());
    }

    // GUARDAR
    @PostMapping
    public String guardarMedida(@ModelAttribute Medida medida, HttpSession session) {
        Object usuarioSesion = session.getAttribute("usuarioLogueado");
        
        if (usuarioSesion != null) {
            Usuario usuarioLogueado = (Usuario) usuarioSesion;
            medida.setUsuario(usuarioLogueado);
            medidaService.guardarMedida(medida);
        }
        return "redirect:/medidas";
    }

    // EDITAR
    @GetMapping("/editar/{id}")
    public String editarMedida(@PathVariable Long id, Model model, HttpSession session) {
        // Buscamos la medida por ID
        Medida medidaAEditar = medidaService.obtenerPorId(id).orElse(new Medida());
        return cargarVistaMedidas(model, session, medidaAEditar);
    }

    // ELIMINAR
    @GetMapping("/eliminar/{id}")
    public String eliminarMedida(@PathVariable Long id, HttpSession session) {
        medidaService.eliminarMedida(id);
        return "redirect:/medidas";
    }

    // MÉTODO AUXILIAR
    private String cargarVistaMedidas(Model model, HttpSession session, Medida medidaFormulario) {
        Object usuarioSesion = session.getAttribute("usuarioLogueado");

        if (usuarioSesion == null) return "redirect:/";

        Usuario usuarioLogueado = (Usuario) usuarioSesion;

        // Cargamos la lista de medidas
        model.addAttribute("listaMedidas", medidaRepository.findByUsuarioId(usuarioLogueado.getId()));
        model.addAttribute("nombreUsuario", usuarioLogueado.getNombre());
        
        // Ponemos en el formulario la medida que nos pasen
        model.addAttribute("nuevaMedida", medidaFormulario);
        
        return "medidas_view";
    }
}