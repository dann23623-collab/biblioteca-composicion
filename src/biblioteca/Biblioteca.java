package biblioteca;

import java.util.ArrayList;

public class Biblioteca {
private String nombre;
private ArrayList<Libro> libros;
Libro libro;
public Biblioteca(String nombre) {
    this.nombre = nombre;
    this.libros = new ArrayList<>();

}

public String getNombre() {
    return nombre;
}
public void setNombre(String nombre) {
    this.nombre = nombre;
}

public void añadirLibro(Libro libro) {

this.libros.add(libro);

}
public void listarLibros() {
    System.out.println("Libros en la biblioteca " + nombre + ":");
    for (Libro libro : libros) {
        libro.imprimir();
        System.out.println("---------------------------------");
    }
}}