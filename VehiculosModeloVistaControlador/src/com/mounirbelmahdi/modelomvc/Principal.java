package com.mounirbelmahdi.modelomvc;

        import com.mounirbelmahdi.modelomvc.gui.VehiculosControlador;
        import com.mounirbelmahdi.modelomvc.gui.VehiculosModelo;
        import com.mounirbelmahdi.modelomvc.gui.Ventana;

public class Principal {
    public static void main(String[] args) {
        Ventana vista = new Ventana();
        VehiculosModelo modelo = new VehiculosModelo();
        VehiculosControlador controlador =new VehiculosControlador(vista, modelo);
    }
}
