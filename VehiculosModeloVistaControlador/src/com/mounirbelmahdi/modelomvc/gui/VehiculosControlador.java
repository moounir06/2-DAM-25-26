package com.mounirbelmahdi.modelomvc.gui;

import com.mounirbelmahdi.modelomvc.base.Coche;
import com.mounirbelmahdi.modelomvc.base.Moto;
import com.mounirbelmahdi.modelomvc.base.Vehiculo;
import com.mounirbelmahdi.modelomvc.util.Util;

import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;
import java.io.*;
import java.util.Collection;
import java.util.Properties;

public class VehiculosControlador implements ActionListener, ListSelectionListener, WindowListener {
    private Ventana vista;
    private VehiculosModelo modelo;
    private File ultimaRutaExportada;

    public VehiculosControlador(Ventana vista, VehiculosModelo modelo){
        this.vista=vista;
        this.modelo=modelo;

        try{
            cargarDatosConfiguracion();
        } catch (IOException e) {
            System.out.println("No existe el fichero de configuracion"+e.getMessage());
        }

        addActionListener(this);
        addWindowListener(this);
        addListSelectionListener(this);
    }

    private void addActionListener(ActionListener listener){
        vista.nuevoButton.addActionListener(listener);
        vista.exportarButton.addActionListener(listener);
        vista.importarButton.addActionListener(listener);
        vista.cocheRadioButton.addActionListener(listener);
        vista.motoRadioButton.addActionListener(listener);
    }

    private boolean hayCamposVacios() {
        if (vista.matriculaTxt.getText().isEmpty() ||
                vista.marcaTxt.getText().isEmpty() ||
                vista.modeloTxt.getText().isEmpty() ||
                vista.fechaMatriculacionDPicker.getText().isEmpty() ||
                vista.plazasKmsLabeltxt.getText().isEmpty()) {
            return true;
        }
        return false;
    }

    private void limpiarCampos(){
        vista.matriculaTxt.setText(null);
        vista.modeloTxt.setText(null);
        vista.marcaTxt.setText(null);
        vista.fechaMatriculacionDPicker.setText(null);
        vista.plazasKmsLabeltxt.setText(null);
        vista.matriculaTxt.requestFocus();
    }

    private void addWindowListener(WindowListener listener){
        vista.frame.addWindowListener(listener);
    }

    private void addListSelectionListener(ListSelectionListener listener){
        vista.list1.addListSelectionListener(listener);
    }

    private void cargarDatosConfiguracion() throws IOException {
        Properties configuracion = new Properties();
        configuracion.load((new FileReader("vehiculos.conf")));
        ultimaRutaExportada=new File (configuracion.getProperty("ultimaRutaExportada"));
    }

    private void actualizarDatosConfiguracion(){
        this.ultimaRutaExportada=ultimaRutaExportada;
    }

    private void guardarConfiguracion() throws IOException {
        Properties configuracion=new Properties();
        configuracion.setProperty("ultimaRutaExportada", ultimaRutaExportada.getAbsolutePath());
        configuracion.store(new PrintWriter("vehiculos.conf"),"Datos configuracion vehiculos");
    }



    @Override
    public void actionPerformed(ActionEvent e) {
        String actionCommand = e.getActionCommand();
        switch (actionCommand){
            case "Nuevo":
                if (hayCamposVacios()){
                    Util.mensajeError("Los siguientes campos no pueden estar vacios \nMatricula\nMarca\nModelo\nFechaMatriculacion" +
                            "\n" + vista.plazasKmsLabeltxt.getText());
                    break;
                }
                if (modelo.existeMatricula(vista.matriculaTxt.getText())){
                    Util.mensajeError("Ya existe un coche con esa matricula\n" + vista.matriculaTxt.getText());
                    break;
                }

                if (vista.cocheRadioButton.isSelected()){
                    modelo.altaCoche(vista.matriculaTxt.getText(),vista.marcaTxt.getText(),vista.modeloTxt.getText()
                    ,vista.fechaMatriculacionDPicker.getDate(), Integer.parseInt(vista.plazasKmsLabel.getText()));
                }
                else {
                    modelo.altaMoto(modelo.altaMoto(vista.matriculaTxt.getText(),vista.marcaTxt.getText(),vista.modeloTxt.getText()
                            ,vista.fechaMatriculacionDPicker.getDate(),Double.parseDouble(vista.plazasKmsLabel.getText())));
                }
                limpiarCampos();


            case "Exportar":

                break;
            case "Importar":
                break;
            case "Moto":
                vista.plazasKmsLabeltxt.setText("Kms");
                break;
            case "Coche":
                vista.plazasKmsLabeltxt.setText("Nº Plazas");
                break;
        }
    }

    @Override
    public void windowOpened(WindowEvent windowEvent) {

    }

    @Override
    public void windowClosing(WindowEvent windowEvent) {
        int resp= Util.mensajeConfirmacion("¿Desea cerrar la ventana?","Salir");
        if (resp==JOptionPane.OK_OPTION){
            try{
                guardarConfiguracion();
            } catch (IOException ex) {
                ex.printStackTrace();
            }
            System.exit(0);
        }
    }

    @Override
    public void windowClosed(WindowEvent windowEvent) {

    }

    @Override
    public void windowIconified(WindowEvent windowEvent) {

    }

    @Override
    public void windowDeiconified(WindowEvent windowEvent) {

    }

    @Override
    public void windowActivated(WindowEvent windowEvent) {

    }

    @Override
    public void windowDeactivated(WindowEvent windowEvent) {

    }

    @Override
    public void valueChanged(ListSelectionEvent e) {
        if (e.getValueIsAdjusting()) {
            Vehiculo vehiculoSeleccionado = (Vehiculo) vista.list1.getSelectedValue();
            vista.matriculaTxt.setText(vehiculoSeleccionado.getMaatricula());
            vista.marcaTxt.setText(vehiculoSeleccionado.getMarca());
            vista.modeloTxt.setText(vehiculoSeleccionado.getModelo());
            vista.fechaMatriculacionDPicker.setDate(vehiculoSeleccionado.getFechaMatriculacion());
            if (vehiculoSeleccionado instanceof Coche) {
                vista.cocheRadioButton.doClick();
                vista.plazasKmsLabeltxt.setText(String.valueOf(((Coche) vehiculoSeleccionado).getNumPlazas()));
            } else {
                vista.motoRadioButton.doClick();
                vista.plazasKmsLabeltxt.setText(String.valueOf(((Moto) vehiculoSeleccionado).getKms()));
            }
        }
    }
}
