package biblioteca.servicio;

import biblioteca.modelo.Libro;
import java.util.ArrayList;
import java.util.List;

/** Centraliza las reglas de negocio de la biblioteca. */
public class BibliotecaServicio {
    private final List<Libro> libros = new ArrayList<>();
    private int siguienteId = 1;

    public BibliotecaServicio() {
        agregarLibro("9780307474278", "Cien años de soledad", "Gabriel García Márquez");
        agregarLibro("9788420412146", "Don Quijote de la Mancha", "Miguel de Cervantes");
        agregarLibro("9788478887195", "El principito", "Antoine de Saint-Exupéry");
    }

    public Libro agregarLibro(String codigo, String titulo, String autor) {
        Libro libro = new Libro(siguienteId++, codigo, titulo, autor);
        libros.add(libro);
        return libro;
    }

    public List<Libro> buscar(String texto) {
        String filtro = texto == null ? "" : texto.trim().toLowerCase();
        return libros.stream().filter(libro -> filtro.isEmpty()
                || libro.getCodigoBarras().toLowerCase().contains(filtro)
                || libro.getTitulo().toLowerCase().contains(filtro)
                || libro.getAutor().toLowerCase().contains(filtro)).toList();
    }

    public Libro buscarPorId(int id) {
        return libros.stream().filter(l -> l.getId() == id).findFirst().orElse(null);
    }

    public Libro buscarPorCodigo(String codigo) {
        return libros.stream().filter(l -> l.getCodigoBarras().equals(codigo.trim())).findFirst().orElse(null);
    }

    public void eliminar(Libro libro) { libros.remove(libro); }
}
