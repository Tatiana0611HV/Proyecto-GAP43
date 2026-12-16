package com.uma.example.springuma.test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoMoreInteractions;
import static org.mockito.Mockito.when;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;


import com.uma.example.springuma.Repository.PacienteRepository;
import com.uma.example.springuma.model.Paciente;
import com.uma.example.springuma.model.PacienteService;

import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)

public class PacienteServiceTest {
     @Mock
    private PacienteRepository pacienteRepository;

    @InjectMocks
    private PacienteService pacienteService;

    // ---------------------------------------------------------------- getAllPacientes

    @Test
    @DisplayName("Comprueba que si no hay pacientes se obtiene una lista vacia")
    public void getAllPacientes_sinPacientes_listaVacia() {
        // Arrange
        when(pacienteRepository.findAll()).thenReturn(List.of());

        // Act
        List<Paciente> resultado = pacienteService.getAllPacientes();

        // Assert
        assertTrue(resultado.isEmpty());
        verify(pacienteRepository).findAll();
    }

    @Test
    @DisplayName("Comprueba que se obtienen todos los pacientes existentes")
    public void getAllPacientes_variosPacientes_devuelveTodos() {
        // Arrange
        Paciente p1 = new Paciente();
        Paciente p2 = new Paciente();
        when(pacienteRepository.findAll()).thenReturn(Arrays.asList(p1, p2));

        // Act
        List<Paciente> resultado = pacienteService.getAllPacientes();

        // Assert
        assertEquals(2, resultado.size());
        verify(pacienteRepository).findAll();
    }

    // ---------------------------------------------------------------- getPacienteById

    @Test
    @DisplayName("Comprueba que se obtiene un paciente existente por su id")
    public void getPacienteById_pacienteExistente_devuelvePaciente() {
        // Arrange
        Paciente paciente = new Paciente();
        paciente.setId(1L);
        when(pacienteRepository.findById(1L)).thenReturn(Optional.of(paciente));

        // Act
        Paciente resultado = pacienteService.getPacienteById(1L);

        // Assert
        assertSame(paciente, resultado);
        verify(pacienteRepository).findById(1L);
    }

    @Test
    @DisplayName("Comprueba que si el paciente no existe se devuelve null")
    public void getPacienteById_pacienteNoExistente_devuelveNull() {
        // Arrange
        when(pacienteRepository.findById(99L)).thenReturn(Optional.empty());

        // Act
        Paciente resultado = pacienteService.getPacienteById(99L);

        // Assert
        assertNull(resultado);
        verify(pacienteRepository).findById(99L);
    }

    // ---------------------------------------------------------------- addPaciente

    @Test
    @DisplayName("Comprueba que al anadir un paciente se le asigna un numero de historial de 9 cifras y se guarda")
    public void addPaciente_pacienteNuevo_asignaHistorialYGuarda() {
        // Arrange
        Paciente paciente = new Paciente();
        when(pacienteRepository.existsByNumHistorialClinico(anyInt())).thenReturn(false);
        when(pacienteRepository.saveAndFlush(paciente)).thenReturn(paciente);

        // Act
        Paciente resultado = pacienteService.addPaciente(paciente);

        // Assert
        assertSame(paciente, resultado);
        assertTrue(resultado.getNumHistorialClinico() >= 100_000_000);
        assertTrue(resultado.getNumHistorialClinico() < 1_000_000_000);
        verify(pacienteRepository).existsByNumHistorialClinico(resultado.getNumHistorialClinico());
        verify(pacienteRepository).saveAndFlush(paciente);
    }

    @Test
    @DisplayName("Comprueba que si el numero generado ya existe se reintenta hasta obtener uno libre")
    public void addPaciente_primerNumeroOcupado_reintentaYGuarda() {
        // Arrange
        Paciente paciente = new Paciente();
        when(pacienteRepository.existsByNumHistorialClinico(anyInt())).thenReturn(true, false);
        when(pacienteRepository.saveAndFlush(paciente)).thenReturn(paciente);

        // Act
        Paciente resultado = pacienteService.addPaciente(paciente);

        // Assert
        assertSame(paciente, resultado);
        verify(pacienteRepository, times(2)).existsByNumHistorialClinico(anyInt());
        verify(pacienteRepository).saveAndFlush(paciente);
    }

    @Test
    @DisplayName("Comprueba que si tras 100 intentos no hay numero libre se lanza excepcion y no se guarda")
    public void addPaciente_todosLosNumerosOcupados_lanzaExcepcion() {
        // Arrange
        Paciente paciente = new Paciente();
        when(pacienteRepository.existsByNumHistorialClinico(anyInt())).thenReturn(true);

        // Act & Assert
        assertThrows(IllegalStateException.class, () -> pacienteService.addPaciente(paciente));

        verify(pacienteRepository, times(100)).existsByNumHistorialClinico(anyInt());
        verify(pacienteRepository, never()).saveAndFlush(paciente);
    }

    // ---------------------------------------------------------------- deletePaciente

    @Test
    @DisplayName("Comprueba que se elimina un paciente existente y se devuelve true")
    public void deletePaciente_pacienteExistente_devuelveTrueYElimina() {
        // Arrange
        when(pacienteRepository.existsById(1L)).thenReturn(true);

        // Act
        boolean resultado = pacienteService.deletePaciente(1L);

        // Assert
        assertTrue(resultado);
        verify(pacienteRepository).existsById(1L);
        verify(pacienteRepository).deleteById(1L);
    }

    @Test
    @DisplayName("Comprueba que si el paciente no existe no se elimina nada y se devuelve false")
    public void deletePaciente_pacienteNoExistente_devuelveFalseYNoElimina() {
        // Arrange
        when(pacienteRepository.existsById(99L)).thenReturn(false);

        // Act
        boolean resultado = pacienteService.deletePaciente(99L);

        // Assert
        assertFalse(resultado);
        verify(pacienteRepository).existsById(99L);
        verify(pacienteRepository, never()).deleteById(99L);
    }

    // ---------------------------------------------------------------- updatePaciente

    @Test
    @DisplayName("Comprueba que actualizar un paciente con id 0 devuelve null sin consultar la base de datos")
    public void updatePaciente_idCero_devuelveNull() {
        // Arrange
        Paciente paciente = new Paciente();
        paciente.setId(0L);

        // Act
        Paciente resultado = pacienteService.updatePaciente(paciente);

        // Assert
        assertNull(resultado);
        verifyNoMoreInteractions(pacienteRepository);
    }

    @Test
    @DisplayName("Comprueba que actualizar un paciente con id negativo devuelve null sin consultar la base de datos")
    public void updatePaciente_idNegativo_devuelveNull() {
        // Arrange
        Paciente paciente = new Paciente();
        paciente.setId(-5L);

        // Act
        Paciente resultado = pacienteService.updatePaciente(paciente);

        // Assert
        assertNull(resultado);
        verifyNoMoreInteractions(pacienteRepository);
    }

    @Test
    @DisplayName("Comprueba que actualizar un paciente que no existe devuelve null y no guarda")
    public void updatePaciente_pacienteNoExistente_devuelveNull() {
        // Arrange
        Paciente paciente = new Paciente();
        paciente.setId(99L);
        when(pacienteRepository.findById(99L)).thenReturn(Optional.empty());

        // Act
        Paciente resultado = pacienteService.updatePaciente(paciente);

        // Assert
        assertNull(resultado);
        verify(pacienteRepository).findById(99L);
        verify(pacienteRepository, never()).saveAndFlush(paciente);
    }

    @Test
    @DisplayName("Comprueba que al actualizar un paciente existente se conserva su numero de historial clinico")
    public void updatePaciente_pacienteExistente_conservaNumHistorialYGuarda() {
        // Arrange
        Paciente existente = new Paciente();
        existente.setId(1L);
        existente.setNumHistorialClinico(123456789);

        Paciente actualizado = new Paciente();
        actualizado.setId(1L);
        actualizado.setNombre("Nombre nuevo");
        actualizado.setNumHistorialClinico(111111111);

        when(pacienteRepository.findById(1L)).thenReturn(Optional.of(existente));
        when(pacienteRepository.saveAndFlush(actualizado)).thenReturn(actualizado);

        // Act
        Paciente resultado = pacienteService.updatePaciente(actualizado);

        // Assert
        assertSame(actualizado, resultado);
        assertEquals(123456789, resultado.getNumHistorialClinico());
        assertEquals("Nombre nuevo", resultado.getNombre());
        verify(pacienteRepository).findById(1L);
        verify(pacienteRepository).saveAndFlush(actualizado);
    }
}
