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

    @Autowired
    private MedidaRepository medidaRepository;

    public Medida agregarMedidaAPaciente(Long pacienteId, Medida medida) {
        Paciente paciente = pacienteRepository.findById(pacienteId)
                .orElseThrow(() -> new RuntimeException("Paciente no encontrado con id: " + pacienteId));
        
        medida.setUsuario(paciente); // Asignamos al usuario
        
        return medidaRepository.save(medida);
    }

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

    // READ
    public List<Paciente> listarTodos() {
        return pacienteRepository.findAll();
    }

    // READ BY ID
    public Optional<Paciente> obtenerPorId(Long id) {
        return pacienteRepository.findById(id);
    }

    // UPDATE
    public Paciente actualizarPaciente(Long id, Paciente nuevosDatos) {
        return pacienteRepository.findById(id).map(pacienteExistente -> {
            // Campos de Usuario
            pacienteExistente.setNombre(nuevosDatos.getNombre());
            pacienteExistente.setEmail(nuevosDatos.getEmail());
            pacienteExistente.setFechaNacimiento(nuevosDatos.getFechaNacimiento());
            
            // Campos de Paciente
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