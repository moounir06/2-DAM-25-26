package com.company;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

public class Main {

    public static void main(String[] args) throws IOException {
        Properties configuracion =  new Properties();
        String usuario="Usuario1";
        String passsword="12345";
        String servidor="localhost";
        int puerto=3304;
        try{
        configuracion.setProperty("user",usuario);
        configuracion.setProperty("passsword", passsword);
        configuracion.setProperty("servidor", servidor);
        configuracion.setProperty("Port", String.valueOf(puerto));

        configuracion.store(new FileOutputStream("configuracion.conf")
                , "Fichero de configuracion");
    } catch (IOException e) {
        e.printStackTrace();
    }

    }
}
