package com.elenajif.editormvc;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

public class Modelo {

    //metodo guardarTexto
    public void guardarTexto(File fichero,String texto) throws FileNotFoundException {
        PrintWriter escritor = new PrintWriter(fichero);
        escritor.println(texto);
        escritor.close();
    }

    //metodo cargarTexto
    public String cargarTexto(File fichero) throws FileNotFoundException {
        Scanner lector = new Scanner(fichero);
        //puedo concatenar
        StringBuilder textoLeido = new StringBuilder();

        while (lector.hasNextLine()) {
            textoLeido.append(lector.nextLine());
        }
        lector.close();
        return textoLeido.toString();
    }

}
