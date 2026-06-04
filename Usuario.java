package biblioteca;
import java.util.ArrayList;
public class Usuario {
    private String nombre;
    private String id;
    private ArrayList <Libro> librosPrestados;

    public Usuario(String nombre, String id) {
        this.nombre = nombre;
        this.id = id;
        this.librosPrestados = new ArrayList<>();
    }
    public String Nombre() {
        return nombre;
    }
    public String Id() {
        return id;
    }
    public ArrayList<Libro> LibrosPrestados() {
        return librosPrestados;
    }
    public void agregarLibro(Libro libro) {
        librosPrestados.add(libro);
    }
    public void devolverLibro(Libro libro) {
        librosPrestados.remove(libro);
}
}
