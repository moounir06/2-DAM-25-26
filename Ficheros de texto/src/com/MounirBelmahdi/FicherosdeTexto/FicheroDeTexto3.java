package com.MounirBelmahdi.FicherosdeTexto;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class FicheroDeTexto3 {
    public static void main(String[] args) throws IOException {
            //Escribir con FileWriter
            FileWriter writer = new FileWriter("fichero3.txt", true);
            writer.write("Traspaso fichero a tetxo \n");
            writer.write("Traspaso fichero a tetxo \n");
            writer.write("Traspaso fichero a tetxo \n");
            writer.close();

            //Leer fichero de texto plano
            File fichero = new File("fichero3.txt");
            Scanner lector = null;

            lector = new Scanner(fichero);
            while (lector.hasNext()){
                System.out.println(lector.nextLine());
            }
            lector.close();

    }
}
