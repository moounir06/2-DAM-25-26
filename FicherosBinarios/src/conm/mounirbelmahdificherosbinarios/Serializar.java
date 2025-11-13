package conm.mounirbelmahdificherosbinarios;

import java.io.*;

public class Serializar {
    public void escribirObjeto(Object objeto) {
        FileOutputStream fichero=null;
        ObjectOutputStream serializador = null;

        try {
            fichero=new FileOutputStream("archivo.dat");
            serializador = new ObjectOutputStream(fichero);

            serializador.writeObject(objeto);
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            if (serializador!=null) {
                try {
                    serializador.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public Object leerObjeto() {
        FileInputStream fichero=null;
        ObjectInputStream serializador=null;
        Object objeto=null;

        try {
            fichero = new FileInputStream("archivo.dat");
            serializador= new ObjectInputStream(fichero);

            objeto = serializador.readObject();

        } catch (FileNotFoundException e) {
            System.out.println("No se encuentra el fichero especificado");
        } catch (IOException e) {
            System.out.println("Error de entrada salida de datos");
        } catch (ClassNotFoundException e) {
            System.out.println("Tipo de objeto no conocido");
        } finally {
            if (serializador!=null) {
                try {
                    serializador.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
        return objeto;
    }
}
