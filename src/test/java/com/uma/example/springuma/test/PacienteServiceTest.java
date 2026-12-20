package com.uma.example.springuma.test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.verifyNoMoreInteractions;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.dao.DataIntegrityViolationException;

import com.uma.example.springuma.Repository.PacienteRepository;
import com.uma.example.springuma.model.Paciente;
import com.uma.example.springuma.model.PacienteService;

@ExtendWith(MockitoExtension.class)
public class PacienteServiceTest {
    @Mock
    private PacienteRepository pacienteRepository;

    @InjectMocks
    private PacienteService pacienteService;

    // ---------------------------------------------------------------- getAllPacientes

    @Test
    @DisplayName("Si el repositorio esta vacio, getAllPacientes devuelve una lista vacia")
    public void getAllPacientes_repositorioVacio_devuelveListaVacia() {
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
        List<Paciente> pacientes = List.of(p1, p2);
        when(pacienteRepository.findAll()).thenReturn(pacientes);

        // Act
        List<Paciente> resultado = pacienteService.getAllPacientes();

        // Assert
        assertEquals(pacientes, resultado);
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

    @Test
    @DisplayName("getPacienteById con id null lanza IllegalArgumentException sin consultar el repositorio")
    public void getPacienteById_idNulo_lanzaIllegalArgumentException() {
        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> pacienteService.getPacienteById(null));
        verifyNoInteractions(pacienteRepository);
    }

    // ---------------------------------------------------------------- existsByDni

    @Test
    @DisplayName("Si el DNI existe, existsByDni devuelve true")
    public void existsByDni_dniExistente_devuelveTrue() {
        // Arrange
        String dni = "12345678Z";
        when(pacienteRepository.existsByDni(dni)).thenReturn(true);

        // Act
        boolean resultado = pacienteService.existsByDni(dni);

        // Assert
        assertTrue(resultado);
        verify(pacienteRepository).existsByDni(dni);
    }

    @Test
    @DisplayName("Si el DNI no existe, existsByDni devuelve false")
    public void existsByDni_dniNoExistente_devuelveFalse() {
        // Arrange
        String dni = "87654321X";
        when(pacienteRepository.existsByDni(dni)).thenReturn(false);

        // Act
        boolean resultado = pacienteService.existsByDni(dni);

        // Assert
        assertFalse(resultado);
        verify(pacienteRepository).existsByDni(dni);
    }

    @Test
    @DisplayName("existsByDni con DNI null lanza IllegalArgumentException sin consultar el repositorio")
    public void existsByDni_dniNulo_lanzaIllegalArgumentException() {
        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> pacienteService.existsByDni(null));
        verifyNoInteractions(pacienteRepository);
    }

    // ---------------------------------------------------------------- addPaciente

    @Test
    @DisplayName("addPaciente con paciente null lanza IllegalArgumentException sin consultar el repositorio")
    public void addPaciente_pacienteNulo_lanzaIllegalArgumentException() {
        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> pacienteService.addPaciente(null));
        verifyNoInteractions(pacienteRepository);
    }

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
        ArgumentCaptor<Integer> numerosConsultados = ArgumentCaptor.forClass(Integer.class);
        verify(pacienteRepository, times(2))
                .existsByNumHistorialClinico(numerosConsultados.capture());
        List<Integer> intentos = numerosConsultados.getAllValues();
        assertEquals(intentos.get(1).intValue(), resultado.getNumHistorialClinico());
        verify(pacienteRepository).saveAndFlush(paciente);
    }

    @Test
    @DisplayName("addPaciente propaga el fallo del repositorio al guardar")
    public void addPaciente_saveAndFlushFalla_propagaExcepcion() {
        // Arrange
        Paciente paciente = new Paciente();
        DataIntegrityViolationException fallo =
                new DataIntegrityViolationException("DNI duplicado");
        when(pacienteRepository.existsByNumHistorialClinico(anyInt())).thenReturn(false);
        when(pacienteRepository.saveAndFlush(paciente)).thenThrow(fallo);

        // Act
        DataIntegrityViolationException resultado = assertThrows(
                DataIntegrityViolationException.class, () -> pacienteService.addPaciente(paciente));

        // Assert
        assertSame(fallo, resultado);
        verify(pacienteRepository).existsByNumHistorialClinico(paciente.getNumHistorialClinico());
        verify(pacienteRepository).saveAndFlush(paciente);
        verifyNoMoreInteractions(pacienteRepository);
    }

    @Test
    @DisplayName("Comprueba que si tras 100 intentos no hay numero libre se lanza excepcion y no se guarda")
    public void addPaciente_todosLosNumerosOcupados_lanzaExcepcion() {
        // Arrange
        Paciente paciente = new Paciente();
        when(pacienteRepository.existsByNumHistorialClinico(anyInt())).thenReturn(true);

        // Act & Assert
        IllegalStateException excepcion = assertThrows(
                IllegalStateException.class, () -> pacienteService.addPaciente(paciente));
        assertEquals(
                "No se pudo generar un número de historial clínico único.",
                excepcion.getMessage());

        ArgumentCaptor<Integer> numerosConsultados = ArgumentCaptor.forClass(Integer.class);
        verify(pacienteRepository, times(100))
                .existsByNumHistorialClinico(numerosConsultados.capture());
        assertTrue(numerosConsultados.getAllValues().stream()
                .allMatch(numero -> numero >= 100_000_000 && numero < 1_000_000_000));
        verifyNoMoreInteractions(pacienteRepository);
    }

    // ---------------------------------------------------------------- deletePaciente

    @Test
    @DisplayName("deletePaciente con id null lanza IllegalArgumentException sin consultar el repositorio")
    public void deletePaciente_idNulo_lanzaIllegalArgumentException() {
        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> pacienteService.deletePaciente(null));
        verifyNoInteractions(pacienteRepository);
    }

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
        verifyNoMoreInteractions(pacienteRepository);
    }

    // ---------------------------------------------------------------- updatePaciente

    @Test
    @DisplayName("updatePaciente con paciente null lanza IllegalArgumentException sin consultar el repositorio")
    public void updatePaciente_pacienteNulo_lanzaIllegalArgumentException() {
        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> pacienteService.updatePaciente(null));
        verifyNoInteractions(pacienteRepository);
    }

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
        verifyNoInteractions(pacienteRepository);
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
        verifyNoInteractions(pacienteRepository);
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
        verifyNoMoreInteractions(pacienteRepository);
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

    @Test
    @DisplayName("updatePaciente propaga el fallo del repositorio al guardar")
    public void updatePaciente_saveAndFlushFalla_propagaExcepcion() {
        // Arrange
        Paciente existente = new Paciente();
        existente.setId(1L);
        existente.setNumHistorialClinico(123456789);

        Paciente actualizado = new Paciente();
        actualizado.setId(1L);
        DataIntegrityViolationException fallo =
                new DataIntegrityViolationException("Fallo de persistencia");
        when(pacienteRepository.findById(1L)).thenReturn(Optional.of(existente));
        when(pacienteRepository.saveAndFlush(actualizado)).thenThrow(fallo);

        // Act
        DataIntegrityViolationException resultado = assertThrows(
                DataIntegrityViolationException.class,
                () -> pacienteService.updatePaciente(actualizado));

        // Assert
        assertSame(fallo, resultado);
        assertEquals(123456789, actualizado.getNumHistorialClinico());
        verify(pacienteRepository).findById(1L);
        verify(pacienteRepository).saveAndFlush(actualizado);
        verifyNoMoreInteractions(pacienteRepository);
    }
}
