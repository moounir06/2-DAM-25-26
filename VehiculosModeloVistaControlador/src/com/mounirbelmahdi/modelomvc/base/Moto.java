package com.mounirbelmahdi.modelomvc.base;

import java.time.LocalDate;

public class Moto extends Vehiculo {
    private double kms;

    public Moto(){
        super();
    }

    public Moto(String maatricula, String marca, String modelo, LocalDate fechaMatriculacion, double kms) {
        super(maatricula, marca, modelo, fechaMatriculacion);
        this.kms=kms;
    }

    public double getKms() {
        return kms;
    }

    public void setKms(double kms) {
        this.kms = kms;
    }

    @Override
    public String toString(){
        return "Moto: " + getMaatricula() + " "+ getMarca()+ "-" + getModelo();
    }
}
