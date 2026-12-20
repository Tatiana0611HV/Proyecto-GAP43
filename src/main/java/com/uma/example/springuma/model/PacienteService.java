package com.uma.example.springuma.model;

import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

import org.springframework.stereotype.Service;

import com.uma.example.springuma.Repository.PacienteRepository;

@Service 
public class PacienteService {
     private final PacienteRepository pacienteRepository;

     public PacienteService(PacienteRepository pacienteRepository) {
        this.pacienteRepository = pacienteRepository;
     }

    // LEE LO QUE HAY  
    public List<Paciente> getAllPacientes() {
        return pacienteRepository.findAll();
    }

    // LEE POR ID
    public Paciente getPacienteById(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("El id no puede ser null.");
        }
        return pacienteRepository.findById(id).orElse(null);
    }

    // VERIFICA SI EXISTE POR DNI
    public boolean existsByDni(String dni) {
        if (dni == null) {
            throw new IllegalArgumentException("El DNI no puede ser null.");
        }
        return pacienteRepository.existsByDni(dni);
    }

    // CREA O ACTUALIZA
    public Paciente addPaciente(Paciente paciente) {
        if (paciente == null) {
            throw new IllegalArgumentException("El paciente no puede ser null.");
        }
        paciente.setNumHistorialClinico(generarNumeroHistorialClinico());
        return pacienteRepository.saveAndFlush(paciente);
    }

    private int generarNumeroHistorialClinico() {
        for (int intento = 0; intento < 100; intento++) {
            int numero = ThreadLocalRandom.current().nextInt(100_000_000, 1_000_000_000);
            if (!pacienteRepository.existsByNumHistorialClinico(numero)) {
                return numero;
            }
        }
        throw new IllegalStateException("No se pudo generar un número de historial clínico único.");
    }

    // ELIMINA
    public boolean deletePaciente(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("El id no puede ser null.");
        }
        if (pacienteRepository.existsById(id)) {
            pacienteRepository.deleteById(id);
            return true;
        }
        return false;
    }

    //ACTUALIZA  //Esto lo he cambiado para que no de error al actualizar un paciente que no existe
    public Paciente updatePaciente(Paciente paciente) {
        if (paciente == null) {
            throw new IllegalArgumentException("El paciente no puede ser null.");
        }
        if (paciente.getId() <= 0) {
            return null;
        }
        Paciente pacienteExistente = pacienteRepository.findById(paciente.getId()).orElse(null);
        if (pacienteExistente == null) {
            return null;
        }
        paciente.setNumHistorialClinico(pacienteExistente.getNumHistorialClinico());
        return pacienteRepository.saveAndFlush(paciente);
    }
}
