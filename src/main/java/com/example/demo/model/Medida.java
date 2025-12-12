package com.example.demo.model;

import java.time.LocalDate;
import java.time.LocalTime;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

@Entity
@Table(name = "medidas")
public class Medida {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Integer valorSistolico;
    private Integer valorDiastolico;
    private LocalDate fecha;
    private LocalTime hora;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "usuario_id", nullable = false) 
    @JsonIgnore
    private Usuario usuario;

    public Medida() {}

    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Integer getValorSistolico() { return valorSistolico; }
    public void setValorSistolico(Integer valorSistolico) { this.valorSistolico = valorSistolico; }
    public Integer getValorDiastolico() { return valorDiastolico; }
    public void setValorDiastolico(Integer valorDiastolico) { this.valorDiastolico = valorDiastolico; }
    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }
    public LocalTime getHora() { return hora; }
    public void setHora(LocalTime hora) { this.hora = hora; }

    // Getter y Setter del Usuario
    public Usuario getUsuario() { return usuario; }
    public void setUsuario(Usuario usuario) { this.usuario = usuario; }
}