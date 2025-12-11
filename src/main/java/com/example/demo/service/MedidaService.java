package com.example.demo.service;

import com.example.demo.model.Medida;
import com.example.demo.repository.MedidaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class MedidaService {

    @Autowired
    private MedidaRepository repository;

    public Medida guardarMedida(Medida medida) {
        return repository.save(medida);
    }

    public List<Medida> listarTodas() {
        return repository.findAll();
    }

    public Optional<Medida> obtenerPorId(Long id) {
        return repository.findById(id);
    }

    public void eliminarMedida(Long id) {
        repository.deleteById(id);
    }
}