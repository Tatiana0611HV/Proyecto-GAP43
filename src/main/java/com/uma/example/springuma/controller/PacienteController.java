package com.uma.example.springuma.controller;

import java.util.List;

import org.springframework.http.MediaType;import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.uma.example.springuma.model.Paciente;
import com.uma.example.springuma.model.PacienteService;

import jakarta.servlet.http.HttpServletResponse;

@RestController
@RequestMapping("/pacientes")
public class PacienteController {
    @Autowired
    
    private PacienteService pacienteService;

    // Devuelve todos los pacientes
    @GetMapping("/pacientes")
    public List<Paciente> getPacientes(){
        return pacienteService.getAllPacientes();
    }
    // Devuelve un paciente por ID
    @GetMapping("/paciente/{id}")   
    public Paciente getPaciente(@PathVariable("id") Long id) {
        return pacienteService.getPacienteById(id);
    }
    // Crea un paciente con el objeto Paciente recibido en formato JSON
    //@PostMapping indica que responde a peticiones HTTP POST.
    // "/paciente" es la URL del endpoint.
    // consumes = application/json indica que espera recibir un JSON.
    @PostMapping(value = "/paciente", consumes = {MediaType.APPLICATION_JSON_VALUE})
    public ResponseEntity<?> savePaciente(@RequestBody Paciente paciente) {
        // Se intenta guardar el paciente y se devuelve un mensaje de éxito o error según corresponda
        try{
            pacienteService.savePaciente(paciente);
            //Si todo va bien devuelve:Código HTTP 200 OK
            return ResponseEntity.ok().body("Un nuevo Paciente se ha anyadido");
        }
        catch(Exception e){
            return ResponseEntity.internalServerError().body("El Paciente ya existe");
        }
    }
    // Actualiza un paciente con el objeto Paciente 
    @PutMapping("/paciente")
    public ResponseEntity<?> updatePaciente(Paciente paciente) {
        // Se intenta actualizar el paciente y se devuelve un mensaje de éxito o error según corresponda
        try{
            pacienteService.updatePaciente(paciente);
            return ResponseEntity.ok().body("El Paciente se ha actualizado");
        }
        catch(Exception e){
            return ResponseEntity.internalServerError().body("Error al actualizar el Paciente");
        }
    }
    // Elimina un paciente con el objeto Paciente
    @DeleteMapping("/paciente") 
    public ResponseEntity<?> deletePaciente(@RequestBody Paciente paciente){
        try{
            pacienteService.deletePaciente(paciente.getId());
            return ResponseEntity.ok().body("El Paciente se ha eliminado");
        }
        catch(Exception e){
            return ResponseEntity.internalServerError().body("Error al eliminar el Paciente");
        }
    }
    // Otra forma de eliminar un paciente con la clave primaria (ID) del objeto Paciente
    @DeleteMapping("/paciente/{id}")
    public ResponseEntity<?> deletePaciente(@PathVariable("id") Long id) {
        try{
            pacienteService.deletePaciente(id);
            return ResponseEntity.ok().body("El Paciente se ha eliminado");
        }
        catch(Exception e){
            return ResponseEntity.internalServerError().body("Error al eliminar el Paciente");
        }
    }
}
