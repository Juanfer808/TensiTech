package com.example.demo.controller;

import java.util.ArrayList;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.ui.Model;

import com.example.demo.model.Medida;
import com.example.demo.model.Usuario;
import com.example.demo.repository.MedidaRepository;
import com.example.demo.service.MedidaService;

import jakarta.servlet.http.HttpSession;

@ExtendWith(MockitoExtension.class)
class MedidaViewControllerTest {

    @Mock
    private MedidaService medidaService;

    @Mock
    private MedidaRepository medidaRepository;

    @Mock
    private Model model;

    @Mock
    private HttpSession session;

    @InjectMocks
    private MedidaViewController medidaViewController;

    @Test
    void listarMedidas_SinSesion() {
        when(session.getAttribute("usuarioLogueado")).thenReturn(null);

        String vista = medidaViewController.listarMedidas(model, session);

        assertEquals("redirect:/", vista);
        verifyNoInteractions(model);
    }

    @Test
    void listarMedidas_ConSesion() {
        Usuario usuario = new Usuario();
        usuario.setId(1L);
        usuario.setNombre("Juan");

        when(session.getAttribute("usuarioLogueado")).thenReturn(usuario);
        when(medidaRepository.findByUsuarioId(1L)).thenReturn(new ArrayList<>());

        String vista = medidaViewController.listarMedidas(model, session);

        assertEquals("medidas_view", vista);
        verify(model).addAttribute(eq("listaMedidas"), any());
        verify(model).addAttribute("nombreUsuario", "Juan");
        verify(model).addAttribute(eq("nuevaMedida"), any(Medida.class));
    }

    @Test
    void guardarMedida_ConSesion() {
        Usuario usuario = new Usuario();
        when(session.getAttribute("usuarioLogueado")).thenReturn(usuario);
        Medida medida = new Medida();

        String vista = medidaViewController.guardarMedida(medida, session);

        assertEquals("redirect:/medidas", vista);
        verify(medidaService).guardarMedida(medida);
        assertEquals(usuario, medida.getUsuario());
    }

    @Test
    void guardarMedida_SinSesion() {
        when(session.getAttribute("usuarioLogueado")).thenReturn(null);
        Medida medida = new Medida();

        String vista = medidaViewController.guardarMedida(medida, session);

        assertEquals("redirect:/medidas", vista);
        verify(medidaService, never()).guardarMedida(any());
    }

    @Test
    void editarMedida_ConSesion() {
        Usuario usuario = new Usuario();
        usuario.setId(1L);
        when(session.getAttribute("usuarioLogueado")).thenReturn(usuario);
        
        Medida medidaExistente = new Medida();
        medidaExistente.setId(10L);
        when(medidaService.obtenerPorId(10L)).thenReturn(Optional.of(medidaExistente));
        when(medidaRepository.findByUsuarioId(1L)).thenReturn(new ArrayList<>());

        String vista = medidaViewController.editarMedida(10L, model, session);

        assertEquals("medidas_view", vista);
        verify(model).addAttribute("nuevaMedida", medidaExistente);
    }

    @Test
    void editarMedida_NoExiste() {
        Usuario usuario = new Usuario();
        usuario.setId(1L);
        when(session.getAttribute("usuarioLogueado")).thenReturn(usuario);
        when(medidaService.obtenerPorId(99L)).thenReturn(Optional.empty());

        medidaViewController.editarMedida(99L, model, session);

        verify(model).addAttribute(eq("nuevaMedida"), any(Medida.class));
    }

    @Test
    void eliminarMedida() {
        String vista = medidaViewController.eliminarMedida(5L, session);

        assertEquals("redirect:/medidas", vista);
        verify(medidaService).eliminarMedida(5L);
    }
}