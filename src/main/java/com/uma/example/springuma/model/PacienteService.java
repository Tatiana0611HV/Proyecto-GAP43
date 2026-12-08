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

    // LEE LO QUE HAY  
    public List<Paciente> getAllPacientes() {
        return pacienteRepository.findAll();
    }

    // LEE POR ID
    public Paciente getPacienteById(Long id) {
        return pacienteRepository.findById(id).orElse(null);
    }

    // CREA O ACTUALIZA
    public Paciente addPaciente(Paciente paciente) {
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

    //ACTUALIZA  //Esto lo he cambiado para que no de error al actualizar un paciente que no existe
    public Paciente updatePaciente(Paciente paciente) {
        if (paciente.getId() <= 0 || !pacienteRepository.existsById(paciente.getId())) {
        return null;
    }
         return pacienteRepository.saveAndFlush(paciente);
    }
}
