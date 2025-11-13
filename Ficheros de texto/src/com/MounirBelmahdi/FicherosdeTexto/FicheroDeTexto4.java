package com.MounirBelmahdi.FicherosdeTexto;

import java.io.*;
import java.nio.Buffer;

public class FicheroDeTexto4 {
    public static void main(String[] args) throws IOException {
        //Con BufferReader /Writer
        FileWriter fw = new FileWriter("fichero4.txt");
        BufferedWriter writer = new BufferedWriter(fw);
        writer.write("texto a escribir");
        writer.close();

        //Leer el fichero
        FileReader fr =new FileReader("fichero4.txt");
        BufferedReader reader =new BufferedReader(fr);
        String Linea;
        while ((Linea=reader.readLine()) != null){
            System.out.println(Linea);
        }
        reader.close();
    }
}
