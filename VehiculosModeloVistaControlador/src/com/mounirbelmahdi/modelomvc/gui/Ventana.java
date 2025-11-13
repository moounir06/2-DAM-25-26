package com.mounirbelmahdi.modelomvc.gui;

import com.mounirbelmahdi.modelomvc.base.Vehiculo;
import com.github.lgooddatepicker.components.DatePicker;


import javax.swing.*;

public class Ventana {
    private JPanel panel1;
    public JRadioButton cocheRadioButton;
    public JRadioButton motoRadioButton;
    public JTextField matriculaTxt;
    public JTextField marcaTxt;
    public JTextField modeloTxt;
    public JLabel plazasKmsLabel;
    public JTextField plazasKmsLabeltxt;
    public JButton nuevoButton;
    public JButton exportarButton;
    public JButton importarButton;
    public JList list1;
    public DatePicker fechaMatriculacionDPicker;

    //creados por mi
    public JFrame frame;
    public DefaultListModel<Vehiculo> dlmVehiculo;

    public Ventana() {
        frame = new JFrame("VehiculosMVC");
        frame.setContentPane(panel1);
        frame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
        frame.setLocationRelativeTo(null);
    }

    private void initComponent(){
        dlmVehiculo=new DefaultListModel<Vehiculo>();
        list1.setModel(dlmVehiculo);
    }

}
