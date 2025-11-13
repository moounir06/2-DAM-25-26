package com.mounirbelmahdi.modelomvc.base;

import java.time.LocalDate;

public class Vehiculo {
    private String maatricula;
    private String marca;
    private String modelo;
    private LocalDate fechaMatriculacion;

    public Vehiculo(){

    }

    public Vehiculo(String maatricula, String marca, String modelo, LocalDate fechaMatriculacion) {
        this.maatricula = maatricula;
        this.marca = marca;
        this.modelo = modelo;
        this.fechaMatriculacion = fechaMatriculacion;
    }

    public String getMaatricula() {
        return maatricula;
    }

    public void setMaatricula(String maatricula) {
        this.maatricula = maatricula;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public LocalDate getFechaMatriculacion() {
        return fechaMatriculacion;
    }

    public void setFechaMatriculacion(LocalDate fechaMatriculacion) {
        this.fechaMatriculacion = fechaMatriculacion;
    }


}
