package com.uma.example.springuma.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import org.springframework.format.annotation.DateTimeFormat;
import  java.util.Date;
import java.util.List;

@Entity
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"}) 
public class Paciente {
    //cuando ingrese un paciente nuevo y se le genera un id
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;
    public long getId() {
        return id;
    }
    public Paciente (){
        
    }
    public void setId(long id) {
        this.id = id;
    }
    //atributos de la clase paciente
    private String nombre;
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    @Column(unique=true)
    private String dni;
    public String getDni() {
        return dni;
    }
    public void setDni(String dni) {
        this.dni = dni;
    }
    private int edad;
    public int getEdad() {
        return edad;
    }
    public void setEdad(int edad) {
        this.edad = edad;
    }
    private Date fechaACV;
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    public Date getFechaACV() {
        return fechaACV;
    }
    public void setFechaACV(Date fechaACV) {
        this.fechaACV = fechaACV;
    }
    private String tipoIctus;
    public String getTipoIctus() {
        return tipoIctus;
    }
    public void setTipoIctus(String tipoIctus) {
        this.tipoIctus = tipoIctus;
    }
    private String areaCerebralAfectada;
    public String getAreaCerebralAfectada() {
        return areaCerebralAfectada;
    }
    public void setAreaCerebralAfectada(String areaCerebralAfectada) {
        this.areaCerebralAfectada = areaCerebralAfectada;
    }
    @Column(unique = true, nullable = false)
    private int numHistorialClinico;
    public int getNumHistorialClinico() {
        return numHistorialClinico;
    }
    public void setNumHistorialClinico(int numHistorialClinico) {
        this.numHistorialClinico = numHistorialClinico;
    }
    @OneToMany   //importante sino no tenia sentido nada 
    private List<InformeClinico> informesClinicos;
    public List<InformeClinico> getInformesClinicos() {
        return informesClinicos;
    }
    public void setInformesClinicos(List<InformeClinico> informesClinicos) {
        this.informesClinicos = informesClinicos;
    } 

}
