package org.example;

public class Main {
    public static void main(String[] args) {

        // Crear autor desde constructor vacío
        Autor a1 = new Autor();
        a1.setNombre("Gabriel García Márquez");
        a1.setNacionalidad("Colombiano");

        // Crear autor usando constructor con parámetros
        Autor a2 = new Autor("Julio Cortázar", "Argentino");

        // Crear libro usando constructor vacío
        Libro l1 = new Libro();
        l1.setTitulo("Cien Años de Soledad");
        l1.setFechaPublicacion("5 de junio de 1967");
        l1.setAutor(a1);

        // Crear libro usando constructor con parámetros
        Libro l2 = new Libro("Rayuela", "28 de junio 1963", a2);

        // MOSTRAR INFORMACIÓN

        System.out.println(a1.toString());
        System.out.println(a2.toString());

        System.out.println(l1.toString());
        System.out.println(l2.toString());

    }
}
