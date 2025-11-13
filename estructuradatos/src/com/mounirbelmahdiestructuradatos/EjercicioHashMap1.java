package com.mounirbelmahdiestructuradatos;

import java.util.*;

public class EjercicioHashMap1 {
    // ArrayList, TreeSet y LinkedList implementan el interface Collection
    // TreeSet y HashSet implementan el interface Set

    public static void main(String[] args) {

        System.out.println("Creamos un Map (mapLibros)");
        Map<String, String> mapLibros = new HashMap<>();
        System.out.println("Añadir un elemento (pareja clave-valor)");
        mapLibros.put("Secuestrado", "Robert Louis Stevenson");
        System.out.println("");

        System.out.println("Mostramos el valor (mapLibros)");
        System.out.println("Autor: " + mapLibros.get("Secuestrado"));
        System.out.println("");

        System.out.println("Añadimos más datos (mapLibros)");
        mapLibros.put("El amor en los tiempos del cólera", "Gabriel García Márquez");
        mapLibros.put("Don Quijote de la Mancha", "Miguel de Cervantes");
        mapLibros.put("Los cuentos de Canterbury", "Geoffrey Chaucer");
        System.out.println("");

        System.out.println("Imprimimos el Map con foreach usando la clave (mapLibros)");
        String autor;
        for (String titulo : mapLibros.keySet()) {
            autor = mapLibros.get(titulo);
            System.out.println(titulo + "-"+autor);
        }
        System.out.println("");

        System.out.println("Obtener un elemento (mapLibros)");
        String tituloLibro = "Secuestrado";
        System.out.println(mapLibros.get(tituloLibro));
        System.out.println("");

        System.out.println("Imprimimos el Map con iterator usando la clave (mapLibros)");
        String titulo;
        Iterator<String> it = mapLibros.keySet().iterator();
        while( it.hasNext()) {
            titulo= it.next(); //devuelve una clave
            autor = mapLibros.get(titulo);
            System.out.println(titulo + "-" + autor);
        }
        System.out.println("");

        System.out.println("Comprobar si existe una clave (mapLibros)");
        if (mapLibros.containsKey("Secuestrado")) {
            System.out.println("El libro existe en tu colección");
        }
        System.out.println("");

        System.out.println("Obtener una Collection con todos los valores (mapLibros)");
        Collection<String> coleccionLibros = mapLibros.values();
        System.out.println("Mostrar values (autores) (mapLibros)");
        for (Object elemento : coleccionLibros)
            System.out.print(elemento +" ");
        System.out.println("");

        System.out.println("Obtener un Set con todas las claves (mapLibros)");
        Set<String> titulos = mapLibros.keySet();
        System.out.println("Mostrar elementos (titulos) (mapLibros)");
        for (Object elemento : titulos)
            System.out.print(elemento +" ");
        System.out.println("");

        System.out.println("Comprobar el tamaño del Map (mapLibros)");
        System.out.println("Tienes " + mapLibros.size() + " libros en tu colección");
        System.out.println("");

        System.out.println("Concatenar todos los elementos de otro Map");
        System.out.println("Creamos otro map masLibros y lo rellenamos");
        Map<String, String> masLibros = new HashMap<>();
        masLibros.put("La montaña mágica", "Tomas Mann");
        masLibros.put("Moby-Dick", "Herman Melville");
        masLibros.put("El cuaderno dorado", "Doris Lessing");
        System.out.println("");

        System.out.println("Ponemos todos los datos de mapLibros en masLibros");
        masLibros.putAll(mapLibros);
        System.out.println("");

        System.out.println("Imprimimos el Map con foreach (mapLibros)");
        for (String titulo1 : mapLibros.keySet()) {
            autor = mapLibros.get(titulo1);
            System.out.println(titulo1 + "-"+autor);
        }
        System.out.println("");

        System.out.println("Imprimimos el Map con foreach (masLibros)");
        Collection<String> coleccionLibros1 = masLibros.values();
        for (String titulo1 : coleccionLibros1) {
            System.out.print(titulo1 + " ");
        }
        System.out.println("");

        System.out.println("Eliminar un elemento (por clave) (mapLibros)");
        titulo = "Secuestrado";
        mapLibros.remove(titulo);
        System.out.println("");

        System.out.println("Imprimimos el Map con foreach (mapLibros)");
        for (String titulo2 : mapLibros.keySet()) {
            autor = mapLibros.get(titulo2);
            System.out.println(titulo2 + "-"+autor);
        }
        System.out.println("");

        System.out.println("Eliminar todos los elementos (mapLibros)");
        mapLibros.clear();
        System.out.println("");

        System.out.println("Comprobar si esta vacío (mapLibros)");
        if (mapLibros.isEmpty()) {
            System.out.println("Tu colección de libros está vacía");
        }

    }
}

