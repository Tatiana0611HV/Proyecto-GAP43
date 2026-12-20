package com.uma.example.springuma.test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.util.Date;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.uma.example.springuma.model.InformeClinico;
import com.uma.example.springuma.model.Paciente;

public class PacienteTest {
    
    // Variable Paciente para probar los métodos de la clase Paciente
    private Paciente paciente;

    // Método que se ejecuta antes de cada prueba para inicializar el objeto Paciente
    @BeforeEach
    public void setUp() {
        paciente = new Paciente();
    }
    // Prueba unitaria para comprobar que un paciente recién creado tiene los valores por defecto
    @Test
    @DisplayName("Comprueba que un paciente recien creado tiene los valores por defecto")
    public void constructorVacio_paciente_valoresPorDefecto() {
        // Comenzamos (paciente creado en setUp)
        long id = paciente.getId();
        String nombre = paciente.getNombre();
        int edad = paciente.getEdad();
        String dni = paciente.getDni();
        Date fechaACV = paciente.getFechaACV();
        String tipoIctus = paciente.getTipoIctus();
        String areaCerebralAfectada = paciente.getAreaCerebralAfectada();
        int numHistorialClinico = paciente.getNumHistorialClinico();
        List<InformeClinico> informesClinicos = paciente.getInformesClinicos();

        // Assert
        // Comprobamos que los valores por defecto son correctos
        assertEquals(0L, id);
        assertNull(nombre);
        assertEquals(0, edad);
        assertNull(dni);
        assertNull(fechaACV);
        assertNull(tipoIctus);
        assertNull(areaCerebralAfectada);
        assertEquals(0, numHistorialClinico);
        assertNull(informesClinicos);
    }

    // Prueba unitaria para comprobar que el id se guarda y se obtiene correctamente
    @Test
    @DisplayName("Comprueba que el id se guarda y se obtiene correctamente")
    public void id_setId_getIdCorrecto() {
        
        // Arrange
        long id = 7L;

        // Act
        paciente.setId(id);

        // Assert
        assertEquals(id, paciente.getId());
    }

    @Test
    @DisplayName("Comprueba que el nombre se guarda y se obtiene correctamente")
    public void nombre_setNombre_getNombreCorrecto() {
        
        // Arrange
        String nombre = "Mateo Benitez Navarro";

        // Act
        paciente.setNombre(nombre);

        // Assert
        assertEquals(nombre, paciente.getNombre());
    }

    @Test
    @DisplayName("Comprueba que el DNI se guarda y se obtiene correctamente")
    public void dni_setDni_getDniCorrecto() {
        // Arrange
        String dni = "12345678Z";

        // Act
        paciente.setDni(dni);

        // Assert
        assertEquals(dni, paciente.getDni());
    }

    @Test
    @DisplayName("Comprueba que la edad se guarda y se obtiene correctamente")
    public void edad_setEdad_getEdadCorrecta() {
        // Arrange
        int edad = 67;

        // Act
        paciente.setEdad(edad);

        // Assert
        assertEquals(edad, paciente.getEdad());
    }

    @Test
    @DisplayName("setFechaACV guarda y devuelve la fecha fija asignada")
    public void setFechaACV_fechaFija_getFechaACVCorrecta() {
        // Arrange
        Date fecha = new Date(0L);

        // Act
        paciente.setFechaACV(fecha);

        // Assert
        assertEquals(fecha, paciente.getFechaACV());
    }

    @Test
    @DisplayName("Comprueba que el tipo de ictus se guarda y se obtiene correctamente")
    public void tipoIctus_setTipoIctus_getTipoIctusCorrecto() {
        // Arrange
        String tipo = "Isquemico";

        // Act
        paciente.setTipoIctus(tipo);

        // Assert
        assertEquals(tipo, paciente.getTipoIctus());
    }

    @Test
    @DisplayName("Comprueba que el area cerebral afectada se guarda y se obtiene correctamente")
    public void areaCerebral_setAreaCerebralAfectada_getAreaCorrecta() {
        // Arrange
        String area = "Arteria cerebral media";

        // Act
        paciente.setAreaCerebralAfectada(area);

        // Assert
        assertEquals(area, paciente.getAreaCerebralAfectada());
    }

    @Test
    @DisplayName("Comprueba que el numero de historial clinico se guarda y se obtiene correctamente")
    public void numHistorialClinico_setNumHistorialClinico_getNumCorrecto() {
        // Arrange
        int numero = 123456789;

        // Act
        paciente.setNumHistorialClinico(numero);

        // Assert
        assertEquals(numero, paciente.getNumHistorialClinico());
    }

    @Test
    @DisplayName("Comprueba que la lista de informes clinicos se guarda y se obtiene correctamente")
    public void informesClinicos_setInformesClinicos_getListaCorrecta() {
        // Arrange
        List<InformeClinico> informes = List.of(new InformeClinico(), new InformeClinico());

        // Act
        paciente.setInformesClinicos(informes);

        // Assert
        assertEquals(informes, paciente.getInformesClinicos());
        assertEquals(2, paciente.getInformesClinicos().size());
    }

    @Test
    @DisplayName("setNombre(null) deja en null el nombre previamente asignado")
    public void setNombre_nullDespuesDeAsignar_getNombreNulo() {
        // Arrange
        String nombre = "Paciente de prueba";
        paciente.setNombre(nombre);

        // Act
        paciente.setNombre(null);

        // Assert
        assertNull(paciente.getNombre());
    }

    @Test
    @DisplayName("setDni(null) deja en null el DNI previamente asignado")
    public void setDni_nullDespuesDeAsignar_getDniNulo() {
        // Arrange
        String dni = "12345678Z";
        paciente.setDni(dni);

        // Act
        paciente.setDni(null);

        // Assert
        assertNull(paciente.getDni());
    }

    @Test
    @DisplayName("setFechaACV(null) deja en null la fecha previamente asignada")
    public void setFechaACV_nullDespuesDeAsignar_getFechaACVNula() {
        // Arrange
        Date fecha = new Date(0L);
        paciente.setFechaACV(fecha);

        // Act
        paciente.setFechaACV(null);

        // Assert
        assertNull(paciente.getFechaACV());
    }

    @Test
    @DisplayName("setTipoIctus(null) deja en null el tipo previamente asignado")
    public void setTipoIctus_nullDespuesDeAsignar_getTipoIctusNulo() {
        // Arrange
        String tipo = "Isquemico";
        paciente.setTipoIctus(tipo);

        // Act
        paciente.setTipoIctus(null);

        // Assert
        assertNull(paciente.getTipoIctus());
    }

    @Test
    @DisplayName("setAreaCerebralAfectada(null) deja en null el area previamente asignada")
    public void setAreaCerebralAfectada_nullDespuesDeAsignar_getAreaCerebralAfectadaNula() {
        // Arrange
        String area = "Arteria cerebral media";
        paciente.setAreaCerebralAfectada(area);

        // Act
        paciente.setAreaCerebralAfectada(null);

        // Assert
        assertNull(paciente.getAreaCerebralAfectada());
    }

    @Test
    @DisplayName("setInformesClinicos(null) deja en null la lista previamente asignada")
    public void setInformesClinicos_nullDespuesDeAsignar_getInformesClinicosNulos() {
        // Arrange
        List<InformeClinico> informes = List.of(new InformeClinico());
        paciente.setInformesClinicos(informes);

        // Act
        paciente.setInformesClinicos(null);

        // Assert
        assertNull(paciente.getInformesClinicos());
    }

    @Test
    @DisplayName("setInformesClinicos(List.of()) devuelve una lista vacia")
    public void setInformesClinicos_listaVacia_getterDevuelveListaVacia() {
        // Arrange
        List<InformeClinico> informesVacios = List.of();

        // Act
        paciente.setInformesClinicos(informesVacios);

        // Assert
        assertEquals(informesVacios, paciente.getInformesClinicos());
    }
}
