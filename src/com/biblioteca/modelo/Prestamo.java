package com.biblioteca.modelo;
import java.time.LocalDate;

public class Prestamo {
    private int id;
    private Usuario usuario; // Relación con Usuario
    private Libro libro;     // Relación con Libro
    private LocalDate fechaPrestamo;

    public Prestamo(int id, Usuario usuario, Libro libro) {
        this.id = id;
        this.usuario = usuario;
        this.libro = libro;
        this.fechaPrestamo = LocalDate.now();
    }

    public void realizarPrestamo() {
        if (libro.isDisponible()) {
            libro.setDisponible(false);
            System.out.println("Préstamo registrado: '" + libro.getTitulo() + "' entregado a " + usuario.getNombre());
        } else {
            System.out.println("Error: El libro '" + libro.getTitulo() + "' no está disponible actualmente.");
        }
    }
}