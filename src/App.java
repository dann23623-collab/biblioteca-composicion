

import biblioteca.Biblioteca;
import biblioteca.Libro;

public class App {
    public static void main(String[] args) throws Exception {
       
        biblioteca.Biblioteca biblioteca = new Biblioteca("Biblioteca Nacional");

        System.out.println("*************  Bienvenido a la " + biblioteca.getNombre() + " *************");
System.out.println("--------------------------------------------------------");
        Libro libro1 = new Libro("Cien Años de Soledad", "Gabriel García Márquez", 1967, "Editorial Sudamericana", "858.67 M566");
        biblioteca.añadirLibro(libro1); 
       
       

    

        Libro libro2 = new Libro("Rayuela", "Julio Cortázar", 1963, "Editorial Sudamericana", "863.55 J667");
        biblioteca.añadirLibro(libro2);
        
       

        Libro libro3 = new Libro("La tía Julia y el escribidor ", "Mario Vargas Llosa", 1977, "Editorial Seix Barral", "863.23 L567");
        biblioteca.añadirLibro(libro3);
        
         biblioteca.listarLibros();
   

     

         
        
    }
}
