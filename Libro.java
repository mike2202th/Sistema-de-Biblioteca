package biblioteca;
public class Libro {
    private String titulo;
    private String autor;
    private String isbn;
    private boolean disponible;

    public Libro(String titulo, String autor, String isbn) {
        this.titulo = titulo;
        this.autor = autor;
        this.isbn = isbn;
        this.disponible = true;
    }
    public String ObtenerTitulo() {
        return titulo;
    }
    public String ObtenerAutor() {
        return autor;
    }
    public String ObtenerIsbn() {
        return isbn;
    }
    public boolean EstaDisponible() {
        return disponible;
    }
    public void Disponible(boolean disponible) {
        this.disponible = disponible;
    }
    public boolean consultarDisponibilidad() {
        return disponible;
}
}
