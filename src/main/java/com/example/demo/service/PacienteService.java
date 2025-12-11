package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.Medida;
import com.example.demo.model.Paciente;
import com.example.demo.repository.MedidaRepository;
import com.example.demo.repository.PacienteRepository;

@Service
public class PacienteService {

    @Autowired
    private PacienteRepository pacienteRepository;

    // NECESARIO: Inyectamos el repositorio de medidas para poder guardarlas desde aquí
    @Autowired
    private MedidaRepository medidaRepository;

    // --- NUEVO MÉTODO (Soluciona el error rojo en tu Controller) ---
    public Medida agregarMedidaAPaciente(Long pacienteId, Medida medida) {
        // 1. Buscamos al paciente por su ID
        Paciente paciente = pacienteRepository.findById(pacienteId)
                .orElseThrow(() -> new RuntimeException("Paciente no encontrado con id: " + pacienteId));
        
        // 2. Vinculamos la medida al paciente encontrado (Foreign Key)
        medida.setPaciente(paciente);
        
        // 3. Guardamos la medida en la base de datos
        return medidaRepository.save(medida);
    }

    // --- MÉTODOS CRUD DE PACIENTE (Los que ya tenías) ---

    // CREATE
    public Paciente registrarPaciente(Paciente paciente) {
        if (pacienteRepository.findByNss(paciente.getNss()) != null) {
            throw new RuntimeException("El NSS ya existe.");
        }
        if (pacienteRepository.findByEmail(paciente.getEmail()) != null) {
            throw new RuntimeException("El email ya existe.");
        }
        return pacienteRepository.save(paciente);
    }

    // READ (Todos)
    public List<Paciente> listarTodos() {
        return pacienteRepository.findAll();
    }

    // READ (Uno)
    public Optional<Paciente> obtenerPorId(Long id) {
        return pacienteRepository.findById(id);
    }

    // UPDATE
    public Paciente actualizarPaciente(Long id, Paciente nuevosDatos) {
        return pacienteRepository.findById(id).map(pacienteExistente -> {
            // Actualizamos campos de Usuario (Padre)
            pacienteExistente.setNombre(nuevosDatos.getNombre());
            pacienteExistente.setEmail(nuevosDatos.getEmail());
            pacienteExistente.setFechaNacimiento(nuevosDatos.getFechaNacimiento());
            
            // Actualizamos campos de Paciente (Hijo)
            pacienteExistente.setNss(nuevosDatos.getNss());
            pacienteExistente.setCiudad(nuevosDatos.getCiudad());
            pacienteExistente.setPais(nuevosDatos.getPais());
            
            return pacienteRepository.save(pacienteExistente);
        }).orElseThrow(() -> new RuntimeException("Paciente no encontrado con id: " + id));
    }

    // DELETE
    public void eliminarPaciente(Long id) {
        if (!pacienteRepository.existsById(id)) {
            throw new RuntimeException("No se puede eliminar. Paciente no encontrado.");
        }
        pacienteRepository.deleteById(id);
    }
}