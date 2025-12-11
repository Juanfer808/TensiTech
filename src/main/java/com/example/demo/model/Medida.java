package com.example.demo.model;

import java.time.LocalDate;
import java.time.LocalTime;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "medidas")
public class Medida {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Valores de la presión arterial (RF1: registrar mediciones)
    @Column(nullable = false)
    private Integer valorSistolico;

    @Column(nullable = false)
    private Integer valorDiastolico;

    // Fecha y hora de la toma (RF2: almacenar fecha y hora)
    @Column(nullable = false)
    private LocalDate fecha;

    @Column(nullable = false)
    private LocalTime hora;

    // --- RELACIÓN CON PACIENTE ---
    // @ManyToOne: Muchas medidas pueden pertenecer a un solo paciente.
    // @JoinColumn: Crea la columna 'paciente_id' en la tabla 'medidas' de la BBDD.
    // @JsonIgnore: IMPORTANTE. Evita que al pedir una medida, el sistema intente
    //              cargar al paciente, y luego las medidas de ese paciente, creando un bucle infinito.
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "paciente_id", nullable = false)
    @JsonIgnore
    private Paciente paciente;

    // --- Constructores ---

    // Constructor vacío (Obligatorio para JPA)
    public Medida() {
    }

    // Constructor para facilitar la creación de objetos (sin ID ni Paciente, que se asignan luego)
    public Medida(Integer valorSistolico, Integer valorDiastolico, LocalDate fecha, LocalTime hora) {
        this.valorSistolico = valorSistolico;
        this.valorDiastolico = valorDiastolico;
        this.fecha = fecha;
        this.hora = hora;
    }

    // --- Getters y Setters ---

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getValorSistolico() {
        return valorSistolico;
    }

    public void setValorSistolico(Integer valorSistolico) {
        this.valorSistolico = valorSistolico;
    }

    public Integer getValorDiastolico() {
        return valorDiastolico;
    }

    public void setValorDiastolico(Integer valorDiastolico) {
        this.valorDiastolico = valorDiastolico;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public LocalTime getHora() {
        return hora;
    }

    public void setHora(LocalTime hora) {
        this.hora = hora;
    }

    public Paciente getPaciente() {
        return paciente;
    }

    public void setPaciente(Paciente paciente) {
        this.paciente = paciente;
    }
}
