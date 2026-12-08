package com.uma.example.springuma.model;

import java.util.List;

import org.springframework.stereotype.Service;

import com.uma.example.springuma.Repository.PacienteRepository;

@Service 
public class PacienteService {
     private final PacienteRepository pacienteRepository;

     public PacienteService(PacienteRepository pacienteRepository) {
        this.pacienteRepository = pacienteRepository;
     }

    // LEE TODO 
    public List<Paciente> getAllPacientes() {
        return pacienteRepository.findAll();
    }

    // LEE POR ID
    public Paciente getPacienteById(Long id) {
        return pacienteRepository.findById(id).orElse(null);
    }

    // CREA O ACTUALIZA
    public Paciente savePaciente(Paciente paciente) {
        return pacienteRepository.saveAndFlush(paciente);
    }

    // ELIMINA
    public boolean deletePaciente(Long id) {
        if (pacienteRepository.existsById(id)) {
            pacienteRepository.deleteById(id);
            return true;
        }
        return false;
    }

    //ACTUALIZA
    public Paciente updatePaciente(Paciente paciente) {
        return pacienteRepository.saveAndFlush(paciente);
    }
}
