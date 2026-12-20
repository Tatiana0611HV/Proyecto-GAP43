package com.uma.example.springuma.test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.time.LocalDateTime;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.uma.example.springuma.model.MedicionGap43;

public class MedicionGap43Test {
     private MedicionGap43 medicion;

    @BeforeEach
    public void setUp() {
        medicion = new MedicionGap43();
    }

    @Test
    @DisplayName("Comprueba que una medicion recien creada tiene id 0 y fecha nula")
    public void medicion_constructorVacio_valoresPorDefecto() {
        // Arrange (medicion creada en setUp)

        // Act
        int id = medicion.getIdMedicionGap43();
        LocalDateTime fecha = medicion.getFechaMedicion();

        // Assert
        assertEquals(0, id);
        assertNull(fecha);
    }

    @Test
    @DisplayName("Comprueba que la fecha de la medicion se guarda y se obtiene correctamente")
    public void fechaMedicion_setFechaMedicion_getFechaCorrecta() {
        // Arrange
        LocalDateTime fecha = LocalDateTime.of(2026, 11, 15, 9, 0);

        // Act
        medicion.setFechaMedicion(fecha);

        // Assert
        assertEquals(fecha, medicion.getFechaMedicion());
    }

    //Verificar que al llamar a setFechaMedicion(null) se borra la fecha que tenía guardada antes.
     @Test
    @DisplayName("setFechaMedicion(null) elimina la fecha asignada previamente")
    public void setFechaMedicion_nullTrasAsignar_getFechaMedicionDevuelveNull(){
        // Arrange
        medicion.setFechaMedicion(LocalDateTime.of(2026, 11, 15, 9, 0));

        // Act
        medicion.setFechaMedicion(null);

        // Assert
        assertNull(medicion.getFechaMedicion());
    }
}
