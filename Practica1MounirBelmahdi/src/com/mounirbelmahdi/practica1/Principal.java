package com.mounirbelmahdi.practica1;

import com.mounirbelmahdi.practica1.gui.RecambioControlador;
import com.mounirbelmahdi.practica1.gui.RecambioModelo;
import com.mounirbelmahdi.practica1.gui.Vista1;

public class Principal {
    public static void main(String[] args) {
        Vista1 vista =new Vista1();
        RecambioModelo modelo =new RecambioModelo();
        RecambioControlador recambio =new RecambioControlador(vista,modelo);
    }
}