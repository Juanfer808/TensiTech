package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.model.Paciente;

@Repository
public interface PacienteRepository extends JpaRepository<Paciente, Long> {
    // Método útil para el login (buscar por email)
    Paciente findByEmail(String email);
    // Método útil para validar duplicados (buscar por NSS)
    Paciente findByNss(String nss);
}
