package com.uma.example.springuma.model;

import jakarta.persistence.Entity;

@Entity
public class MedicionGap43 {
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
