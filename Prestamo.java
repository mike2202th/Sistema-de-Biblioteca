package biblioteca;
public class Prestamo {
    private String fecha;
    private Usuario usuario;
    private Libro libro;

    public Prestamo(String fecha, Usuario usuario, Libro libro) {
        this.fecha = fecha;
        this.usuario = usuario;
        this.libro = libro;
    }
    public void prestarLibro() {
        if (libro.consultarDisponibilidad()) {
            libro.Disponible(false);
            usuario.agregarLibro(libro);

            System.out.println("Prestamo realizado");
        } else {
            System.out.println("El libro no esta disponible.");
        }
    }
    public void devolverLibro() {
        libro.Disponible(true);
        usuario.devolverLibro(libro);

        System.out.println("Libro devuelto");
    }
    public String Fecha() {
        return fecha;
    }
    public Usuario Usuario() {
        return usuario;
    }
    public Libro Libro() {
        return libro;
}
}
