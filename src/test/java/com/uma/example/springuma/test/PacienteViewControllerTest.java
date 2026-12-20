package com.uma.example.springuma.test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.ui.ExtendedModelMap;

import com.uma.example.springuma.controller.PacienteViewController;
import com.uma.example.springuma.model.Paciente;
import com.uma.example.springuma.model.PacienteService;

@ExtendWith(MockitoExtension.class)
class PacienteViewControllerTest {

    @Mock
    private PacienteService pacienteService;

    @Test
    //Crea un nuevo paciente con DNI duplicado
    //Verifica que se vuelve al formulario con mensaje de error
    //Verifica que no se llama al servicio para guardar el paciente
    //Verifica que el paciente se mantiene en el formulario

    void createPaciente_dniDuplicado_vuelveAlFormularioConError() {
        Paciente paciente = new Paciente();
        paciente.setDni("12345678A");
        ExtendedModelMap model = new ExtendedModelMap();
        when(pacienteService.existsByDni(paciente.getDni())).thenReturn(true);

        String vista = new PacienteViewController(pacienteService).createPaciente(paciente, model);

        assertEquals("addPaciente", vista);
        assertEquals("Ya existe un paciente con ese DNI.", model.getAttribute("error"));
        assertSame(paciente, model.getAttribute("paciente"));
        verify(pacienteService, never()).addPaciente(paciente);
    }

    //Crea un nuevo paciente con DNI nuevo
    //Verifica que se llama al servicio para guardar el paciente
    //Verifica que se redirige a la lista de pacientes
    @Test
    void createPaciente_dniNuevo_guardaYRedirige() {
        Paciente paciente = new Paciente();
        paciente.setDni("12345678A");
        when(pacienteService.existsByDni(paciente.getDni())).thenReturn(false);

        String vista = new PacienteViewController(pacienteService)
                .createPaciente(paciente, new ExtendedModelMap());

        assertEquals("redirect:/pacientes/listPacientes", vista);
        verify(pacienteService).addPaciente(paciente);
    }
}
