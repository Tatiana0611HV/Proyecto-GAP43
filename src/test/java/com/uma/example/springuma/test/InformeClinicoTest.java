package com.uma.example.springuma.test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.time.LocalDateTime;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.uma.example.springuma.model.InformeClinico;
import com.uma.example.springuma.model.MedicionGap43;
import com.uma.example.springuma.model.Paciente;

public class InformeClinicoTest {
     private InformeClinico informe;

    @BeforeEach
    public void setUp() {
        informe = new InformeClinico();
    }

    @Test
    @DisplayName("Comprueba que el id se guarda y se obtiene correctamente")
    public void id_setId_getIdCorrecto() {
        // Arrange
        int id = 3;

        // Act
        informe.setId(id);

        // Assert
        assertEquals(id, informe.getId());
    }

    @Test
    @DisplayName("Comprueba que la fecha del informe se guarda y se obtiene correctamente")
    public void fechaInforme_setFechaInforme_getFechaCorrecta() {
        // Arrange
        LocalDateTime fecha = LocalDateTime.of(2026, 12, 1, 10, 30);

        // Act
        informe.setFechaInforme(fecha);

        // Assert
        assertEquals(fecha, informe.getFechaInforme());
    }

    @Test
    @DisplayName("Comprueba que la observacion clinica se guarda y se obtiene correctamente")
    public void observacionClinica_setObservacionClinica_getObservacionCorrecta() {
        // Arrange
        String observacion = "El paciente mejora la movilidad del brazo derecho";

        // Act
        informe.setObservacionClinica(observacion);

        // Assert
        assertEquals(observacion, informe.getObservacionClinica());
    }

    @Test
    @DisplayName("Comprueba que la evaluacion de la terapia se guarda y se obtiene correctamente")
    public void evaluacionTerapia_setEvaluacionTerapia_getEvaluacionCorrecta() {
        // Arrange
        String evaluacion = "Respuesta neuroplastica adecuada";

        // Act
        informe.setEvaluacionTerapia(evaluacion);

        // Assert
        assertEquals(evaluacion, informe.getEvaluacionTerapia());
    }

    @Test
    @DisplayName("Comprueba que la lista de mediciones se guarda y se obtiene correctamente")
    public void mediciones_setMedicionesGap43_getListaCorrecta() {
        // Arrange
        List<MedicionGap43> mediciones = List.of(new MedicionGap43(), new MedicionGap43());

        // Act
        informe.setMedicionesGap43(mediciones);

        // Assert
        assertEquals(mediciones, informe.getMedicionesGap43());
        assertEquals(2, informe.getMedicionesGap43().size());
    }

    @Test
    @DisplayName("Comprueba que asignar un paciente lanza excepcion porque el metodo no esta implementado")
    public void setPaciente_metodoNoImplementado_lanzaUnsupportedOperationException() {
        // Arrange
        Paciente paciente = new Paciente();

        // Act & Assert
        assertThrows(UnsupportedOperationException.class, () -> informe.setPaciente(paciente));
    }
}
