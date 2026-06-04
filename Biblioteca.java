package biblioteca;
import java.util.Scanner;
public class Biblioteca {
public static void main(String[] args) {
       
        Libro libro1 = new Libro(
                "Cronicas de una muerte anunciada",
                "Gabriel García Márquez",
                "978-0123456789");

        Usuario usuario1 = new Usuario(
                "Michael Cabrera",
                "U001");

        Prestamo prestamo1 = new Prestamo(
                "01/01/2026",
                usuario1,
                libro1);
        System.out.println("Libro 1: " + libro1.ObtenerTitulo());
        System.out.println("Disponible: " + libro1.consultarDisponibilidad());

        prestamo1.prestarLibro();
        
        if (libro1.consultarDisponibilidad() == false) {
            System.out.println("El libro " + libro1.ObtenerTitulo() + " no esta disponible");
            System.out.println("Debe esperar a su devolucion");
        }
        
        prestamo1.devolverLibro();

        System.out.println("Disponible: " + libro1.consultarDisponibilidad());
    }
    
}
