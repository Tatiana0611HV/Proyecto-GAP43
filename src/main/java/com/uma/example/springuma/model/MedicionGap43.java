package com.uma.example.springuma.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class MedicionGap43 {
    //faltaban @id y @generatedvalue sino nada funcionaba y no se guardaba en la base de datos
    @Id
    @GeneratedValue
    private int idMedicionGap43;
    public int getIdMedicionGap43() {
        return idMedicionGap43;
    }
    
    private java.time.LocalDateTime fechaMedicion;
    public java.time.LocalDateTime getFechaMedicion() {
        return fechaMedicion;
    }
    public void setFechaMedicion(java.time.LocalDateTime fechaMedicion) {
        this.fechaMedicion = fechaMedicion;
    }


}
