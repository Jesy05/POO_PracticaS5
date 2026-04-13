package com.biblioteca.main;

import com.biblioteca.modelo.Libro;
import com.biblioteca.modelo.Usuario;
import com.biblioteca.modelo.Prestamo;

public class Main {
    public static void main(String[] args) {
        // objetos
        Libro libro1 = new Libro(101, "Cien años de soledad", "Gabriel García Márquez");
        Usuario usuario1 = new Usuario(1, "Jesy Nicole", "jgonzalezj@uamv.edu.ni");

        // préstamo
        Prestamo p1 = new Prestamo(1, usuario1, libro1);
        p1.realizarPrestamo();

        // prestar el mismo libro de nuevo para probar
        Prestamo p2 = new Prestamo(2, usuario1, libro1);
        p2.realizarPrestamo();
    }
}