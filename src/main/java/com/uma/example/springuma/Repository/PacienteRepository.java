package com.uma.example.springuma.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.uma.example.springuma.model.Paciente;

public interface PacienteRepository extends JpaRepository<Paciente, Long> {
    //Verificación numHistorialClinico único 
    boolean existsByNumHistorialClinico(int numHistorialClinico);
}
