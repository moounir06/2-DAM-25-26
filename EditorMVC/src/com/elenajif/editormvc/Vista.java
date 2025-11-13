package com.elenajif.editormvc;

import javax.swing.*;

public class Vista {
    private JPanel panel1;
    JTextArea textArea1;

    //creados por mi
    private JFrame frame;
    JMenuItem itemGuardar;
    JMenuItem itemAbrir;

    public Vista() {
        frame = new JFrame("EditorMVC");
        frame.setContentPane(panel1);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();

        crearBarraMenu();
        frame.setVisible(true);
        frame.setLocationRelativeTo(null);
    }

    public void crearBarraMenu() {
        JMenuBar barra= new JMenuBar();
        JMenu menu = new JMenu("Archivo");

        itemGuardar=new JMenuItem("Guardar");
        itemAbrir = new JMenuItem("Abrir");

        //añado los actionCommand (para poder reconocer el boton del evento)
        itemGuardar.setActionCommand("guardar");
        itemAbrir.setActionCommand("abrir");

        menu.add(itemAbrir);
        menu.add(itemGuardar);
        barra.add(menu);
        frame.setJMenuBar(barra);
    }
}
