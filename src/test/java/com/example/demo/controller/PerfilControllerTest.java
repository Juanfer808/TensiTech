package com.example.demo.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.DisplayName;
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

import com.example.demo.model.Paciente;
import com.example.demo.model.Usuario;

import jakarta.servlet.http.HttpSession;

@ExtendWith(MockitoExtension.class)
class PerfilControllerTest {

    @Mock
    private Model model;

    @Mock
    private HttpSession session;

    @InjectMocks
    private PerfilController perfilController;

    @Test
    @DisplayName("Ver perfil sin sesión iniciada debe redirigir al login")
    void testVerPerfil_SinSesion_RedirigeLogin() {
        // Arrange
        when(session.getAttribute("usuarioLogueado")).thenReturn(null);

        // Act
        String vista = perfilController.verPerfil(model, session);

        // Assert
        assertEquals("redirect:/", vista);
        verifyNoInteractions(model);
    }

    @Test
    @DisplayName("Ver perfil como Paciente debe añadir atributos específicos y retornar vista perfil")
    void testVerPerfil_ComoPaciente_RetornaVistaPerfil() {
        // Arrange
        Paciente pacienteMock = new Paciente();
        when(session.getAttribute("usuarioLogueado")).thenReturn(pacienteMock);

        // Act
        String vista = perfilController.verPerfil(model, session);

        // Assert
        assertEquals("perfil", vista);
        verify(model).addAttribute("usuario", pacienteMock);
        verify(model).addAttribute("esPaciente", true);
        verify(model).addAttribute("datosPaciente", pacienteMock);
    }

    @Test
    @DisplayName("Ver perfil como Usuario estándar debe excluir datos de paciente")
    void testVerPerfil_ComoUsuario_RetornaVistaPerfil() {
        // Arrange
        Usuario usuarioMock = new Usuario();
        when(session.getAttribute("usuarioLogueado")).thenReturn(usuarioMock);

        // Act
        String vista = perfilController.verPerfil(model, session);

        // Assert
        assertEquals("perfil", vista);
        verify(model).addAttribute("usuario", usuarioMock);
        verify(model).addAttribute("esPaciente", false);
        verify(model, never()).addAttribute(eq("datosPaciente"), any());
    }
}