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
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.ui.Model;

import com.example.demo.model.Paciente;
import com.example.demo.model.Usuario;
import com.example.demo.repository.UsuarioRepository;
import com.example.demo.service.PacienteService;

import jakarta.servlet.http.HttpSession;

@ExtendWith(MockitoExtension.class)
class AuthControllerTest {

    @Mock
    private UsuarioRepository usuarioRepository;

    @Mock
    private PacienteService pacienteService;

    @Mock
    private HttpSession session;

    @Mock
    private Model model;

    @InjectMocks
    private AuthController authController;

    @Test
    @DisplayName("Mostrar login debe retornar la vista login")
    void testMostrarLogin() {
        // Arrange & Act
        String vista = authController.mostrarLogin();

        // Assert
        assertEquals("login", vista);
    }

    @Test
    @DisplayName("Login exitoso debe guardar usuario en sesión y redirigir a perfil")
    void testProcesarLogin_Exito() {
        // Arrange
        String email = "test@test.com";
        String pass = "1234";
        Usuario usuarioMock = new Usuario();
        usuarioMock.setEmail(email);
        usuarioMock.setContraseña(pass);

        when(usuarioRepository.findByEmail(email)).thenReturn(usuarioMock);

        // Act
        String vista = authController.procesarLogin(email, pass, session, model);

        // Assert
        verify(session).setAttribute("usuarioLogueado", usuarioMock);
        assertEquals("redirect:/perfil", vista);
    }

    @Test
    @DisplayName("Login fallido por credenciales incorrectas debe retornar a login con error")
    void testProcesarLogin_Fallo() {
        // Arrange
        String email = "test@test.com";
        String pass = "1234";
        Usuario usuarioMock = new Usuario();
        usuarioMock.setEmail(email);
        usuarioMock.setContraseña("otraPassword");

        when(usuarioRepository.findByEmail(email)).thenReturn(usuarioMock);

        // Act
        String vista = authController.procesarLogin(email, pass, session, model);

        // Assert
        verify(model).addAttribute(eq("error"), any(String.class));
        verify(session, never()).setAttribute(eq("usuarioLogueado"), any());
        assertEquals("login", vista);
    }

    @Test
    @DisplayName("Mostrar registro debe añadir un nuevo paciente al modelo y retornar vista registro")
    void testMostrarRegistro() {
        // Arrange & Act
        String vista = authController.mostrarRegistro(model);

        // Assert
        verify(model).addAttribute(eq("nuevoPaciente"), any(Paciente.class));
        assertEquals("registro", vista);
    }

    @Test
    @DisplayName("Procesar registro de Usuario (sin NSS) debe guardar en repositorio de usuarios")
    void testProcesarRegistro_Usuario() {
        // Arrange
        Paciente datosFormulario = new Paciente();
        datosFormulario.setNombre("Usuario Test");
        datosFormulario.setEmail("user@test.com");
        datosFormulario.setContraseña("1234");
        datosFormulario.setNss("");

        // Act
        String vista = authController.procesarRegistro(datosFormulario);

        // Assert
        verify(usuarioRepository).save(any(Usuario.class));
        verify(pacienteService, never()).registrarPaciente(any());
        assertEquals("redirect:/", vista);
    }

    @Test
    @DisplayName("Procesar registro de Paciente (con NSS) debe llamar al servicio de pacientes")
    void testProcesarRegistro_Paciente() {
        // Arrange
        Paciente datosFormulario = new Paciente();
        datosFormulario.setNombre("Paciente Test");
        datosFormulario.setNss("12345678");

        // Act
        String vista = authController.procesarRegistro(datosFormulario);

        // Assert
        verify(pacienteService).registrarPaciente(datosFormulario);
        verify(usuarioRepository, never()).save(any(Usuario.class));
        assertEquals("redirect:/", vista);
    }

    @Test
    @DisplayName("Logout debe invalidar la sesión y redirigir al login")
    void testLogout() {
        // Arrange & Act
        String vista = authController.logout(session);

        // Assert
        verify(session).invalidate();
        assertEquals("redirect:/", vista);
    }
}