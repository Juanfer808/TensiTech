package com.example.demo.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "pacientes")
@PrimaryKeyJoinColumn(name = "usuario_id") // Esta es la clave: Une la tabla 'pacientes' con 'usuarios'
public class Paciente extends Usuario {

    // Requisito RF4: El NSS es obligatorio y único para el paciente
    @Column(nullable = false, unique = true)
    private String nss;

    private String ciudad;
    private String pais;

    // Relación RF2: Un paciente tiene un historial de medidas
    // 'cascade = CascadeType.ALL' significa que si borras al paciente, se borran sus medidas
    @OneToMany(mappedBy = "paciente", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Medida> medidas;

    // Constructor vacío (obligatorio para JPA)
    public Paciente() {
    }

    // Constructor completo (útil para crear objetos en el código)
    public Paciente(String email, String nombre, String contraseña, LocalDate fechaNacimiento, String nss, String ciudad, String pais) {
        super(email, nombre, contraseña, fechaNacimiento); // Llama al constructor de Usuario
        this.nss = nss;
        this.ciudad = ciudad;
        this.pais = pais;
    }

    // --- Getters y Setters ---

    public String getNss() {
        return nss;
    }

    public void setNss(String nss) {
        this.nss = nss;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public String getPais() {
        return pais;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }

    public List<Medida> getMedidas() {
        return medidas;
    }

    public void setMedidas(List<Medida> medidas) {
        this.medidas = medidas;
    }
}