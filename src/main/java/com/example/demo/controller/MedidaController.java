package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.Medida;
import com.example.demo.repository.MedidaRepository;
import com.example.demo.service.PacienteService;

@RestController
@RequestMapping("/api/medidas")
public class MedidaController {

    @Autowired
    private MedidaRepository medidaRepository;

    @Autowired
    private PacienteService pacienteService;

    // CREAR
    @PostMapping("/paciente/{usuarioId}")
    public Medida crearMedida(@PathVariable Long usuarioId, @RequestBody Medida medida) {
        // Reutilizamos el servicio (Paciente hereda de Usuario)
        return pacienteService.agregarMedidaAPaciente(usuarioId, medida);
    }

    // LEER
    @GetMapping("/paciente/{usuarioId}")
    public List<Medida> obtenerHistorialUsuario(@PathVariable Long usuarioId) {
        return medidaRepository.findByUsuarioId(usuarioId); 
    }

    @GetMapping("/{id}")
    public ResponseEntity<Medida> obtenerPorId(@PathVariable Long id) {
        return medidaRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> borrar(@PathVariable Long id) {
        if (!medidaRepository.existsById(id)) return ResponseEntity.notFound().build();
        medidaRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}