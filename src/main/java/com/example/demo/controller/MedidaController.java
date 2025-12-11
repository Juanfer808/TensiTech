package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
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

    // --- CREATE ---
    // Opción A: Lo mantienes en PacienteController (como vimos antes).
    // Opción B: Lo haces aquí, pero OBLIGANDO a pasar el ID del paciente.
    @PostMapping("/paciente/{pacienteId}")
    public Medida crearMedida(@PathVariable Long pacienteId, @RequestBody Medida medida) {
        // Reutilizamos la lógica del servicio que vincula al paciente
        return pacienteService.agregarMedidaAPaciente(pacienteId, medida);
    }

    // --- READ (LISTA FILTRADA) ---
    // CAMBIO IMPORTANTE: En lugar de obtenerTodas(), obtenemos las de un paciente
    @GetMapping("/paciente/{pacienteId}")
    public List<Medida> obtenerHistorialPaciente(@PathVariable Long pacienteId) {
        return medidaRepository.findByPacienteId(pacienteId); // Método que añadimos al repositorio
    }

    // --- READ (UNA) ---
    // Este se queda IGUAL que en tu código original
    @GetMapping("/{id}")
    public ResponseEntity<Medida> obtenerPorId(@PathVariable Long id) {
        return medidaRepository.findById(id)
                .map(medida -> ResponseEntity.ok(medida))
                .orElse(ResponseEntity.notFound().build());
    }

    // --- UPDATE ---
    // Este se queda casi IGUAL, solo aseguramos que no se pierda el paciente
    @PutMapping("/{id}")
    public ResponseEntity<Medida> actualizar(@PathVariable Long id, @RequestBody Medida medidaNueva) {
        return medidaRepository.findById(id).map(m -> {
            m.setValorSistolico(medidaNueva.getValorSistolico());
            m.setValorDiastolico(medidaNueva.getValorDiastolico());
            m.setFecha(medidaNueva.getFecha());
            m.setHora(medidaNueva.getHora());
            // NO tocamos m.setPaciente(...) para mantener el dueño original
            return ResponseEntity.ok(medidaRepository.save(m));
        }).orElse(ResponseEntity.notFound().build());
    }

    // --- DELETE ---
    // Este se queda IGUAL que en tu código original
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> borrar(@PathVariable Long id) {
        if (!medidaRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        medidaRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}