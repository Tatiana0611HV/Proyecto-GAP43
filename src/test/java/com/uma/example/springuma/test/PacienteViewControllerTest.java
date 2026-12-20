package com.uma.example.springuma.test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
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

    @InjectMocks
    private PacienteViewController controller;

    @Test
    //Crea un nuevo paciente con DNI duplicado
    //Verifica que se vuelve al formulario con mensaje de error
    //Verifica que no se llama al servicio para guardar el paciente
    //Verifica que el paciente se mantiene en el formulario
    @DisplayName("Si el DNI ya existe se vuelve al formulario con un mensaje de error y no se guarda")
    public void createPaciente_dniDuplicado_vuelveAlFormularioConError() {
        // Arrange
        Paciente paciente = new Paciente();
        paciente.setDni("12345678A");
        ExtendedModelMap model = new ExtendedModelMap();
        when(pacienteService.existsByDni("12345678A")).thenReturn(true);

        // Act
        String vista = controller.createPaciente(paciente, model);

        // Assert
        assertEquals("addPaciente", vista);
        assertEquals("Ya existe un paciente con ese DNI.", model.getAttribute("error"));
        assertSame(paciente, model.getAttribute("paciente"));
        verify(pacienteService, never()).addPaciente(paciente);
    }

    //Crea un nuevo paciente con DNI nuevo
    //Verifica que se llama al servicio para guardar el paciente
    //Verifica que se redirige a la lista de pacientes
   @Test
    @DisplayName("Si el DNI es nuevo se guarda el paciente y se redirige al listado")
    public void createPaciente_dniNuevo_guardaYRedirige() {
        // Arrange
        Paciente paciente = new Paciente();
        paciente.setDni("12345678A");
        when(pacienteService.existsByDni("12345678A")).thenReturn(false);

        // Act
        String vista = controller.createPaciente(paciente, new ExtendedModelMap());

        // Assert
        assertEquals("redirect:/pacientes/listPacientes", vista);
        verify(pacienteService).addPaciente(paciente);
    }
}
