package com.example.demo;

import com.example.demo.model.Medida;
import com.example.demo.model.Paciente;
import com.example.demo.repository.MedidaRepository;
import com.example.demo.repository.PacienteRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.time.LocalDate;
import java.time.LocalTime;

@Component
public class DataLoader implements CommandLineRunner {

    private final PacienteRepository pacienteRepository;
    private final MedidaRepository medidaRepository;

    public DataLoader(PacienteRepository pacienteRepository, MedidaRepository medidaRepository) {
        this.pacienteRepository = pacienteRepository;
        this.medidaRepository = medidaRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        if (pacienteRepository.count() == 0) {
            // Crear Paciente
            Paciente p = new Paciente();
            p.setNombre("Juan Prueba");
            p.setEmail("juan@uma.es");
            p.setContraseña("1234");
            p.setFechaNacimiento(LocalDate.of(1990, 5, 20));
            p.setNss("NSS-12345");
            p.setCiudad("Málaga");
            p.setPais("España");
            
            pacienteRepository.save(p);

            // Crear Medida de prueba
            Medida m = new Medida();
            m.setValorSistolico(120);
            m.setValorDiastolico(80);
            m.setFecha(LocalDate.now());
            m.setHora(LocalTime.now().withNano(0));
            m.setUsuario(p); 
            
            medidaRepository.save(m);
            
            System.out.println("DATOS DE PRUEBA CARGADOS CORRECTAMENTE");
        }
    }
}