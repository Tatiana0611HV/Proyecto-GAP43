package com.uma.example.springuma.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.uma.example.springuma.model.Paciente;
import com.uma.example.springuma.model.PacienteService;
import org.springframework.ui.Model;



@Controller
@RequestMapping("/pacientes")
public class PacienteViewController {   
    private PacienteService pacienteService;

    public PacienteViewController(PacienteService pacienteService) {
        this.pacienteService = pacienteService;
    }

    /*---Devuelve el formulario para listar las cuentas del sistema---*/
    @GetMapping("/listPacientes")
    public String listPacienteView(Model model) {
        model.addAttribute("pacientes", pacienteService.getAllPacientes());
        return "listPacientes";
    }
    	/*---Devuelve el formulario para anyadir una nueva cuenta con una cuenta vacia---*/
    @GetMapping("/addPaciente")
    public String addPacienteView(Model model) {
        model.addAttribute("paciente", new Paciente());
        return "addPaciente";   
    }

    @PostMapping("/addPaciente")
    public String createPaciente(@ModelAttribute Paciente paciente) {
        pacienteService.addPaciente(paciente);
        return "redirect:/pacientes/listPacientes";
    }

    @PutMapping("/editPaciente")
    public String updatePaciente(@ModelAttribute Paciente paciente, Model model) {
        if (pacienteService.updatePaciente(paciente) == null) {
            model.addAttribute("error", "No se encontró el paciente para actualizar.");
            return "editPaciente";
        }
        return "redirect:/pacientes/listPacientes";
    }

    	/*---Devuelve el formulario para editar una Cuenta---*/
    @GetMapping("/editPaciente/{id}")
    public String editPacienteView(@PathVariable("id") Long id, Model model) {
        model.addAttribute("paciente", pacienteService.getPacienteById(id));
        return "editPaciente";
    }

    //Para ver la plantilla de la interfaz
    @GetMapping("/Interfaz")
    public String mostrarInterfaz() {
    return "Interfaz";
}

   

}
