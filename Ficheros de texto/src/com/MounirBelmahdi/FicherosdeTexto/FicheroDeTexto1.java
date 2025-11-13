package com.MounirBelmahdi.FicherosdeTexto;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

public class FicheroDeTexto1 {
    public static void main(String[] args) throws FileNotFoundException {
        //escribir ficheros de texto
        PrintWriter escritor = null;
        escritor = new PrintWriter("fichero1.txt");
        escritor.println("Esto es una linea de texto");
        escritor.close();

        //Leer ficheros de texto
        File fichero = new File("fichero1.txt");
        Scanner lector = null;
        lector = new Scanner(fichero);
        while (lector.hasNext()){
            System.out.println(lector.nextLine());
        }
        lector.close();
        //CTRL+ALT+L -> tabular
    }

}
