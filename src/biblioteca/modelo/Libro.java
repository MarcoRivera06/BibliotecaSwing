package biblioteca.modelo;

/** Entidad que representa un libro del catálogo. */
public class Libro {
    private final int id;
    private final String codigoBarras;
    private final String titulo;
    private final String autor;
    private boolean prestado;

    public Libro(int id, String codigoBarras, String titulo, String autor) {
        this.id = id;
        this.codigoBarras = codigoBarras;
        this.titulo = titulo;
        this.autor = autor;
    }

    public int getId() { return id; }
    public String getCodigoBarras() { return codigoBarras; }
    public String getTitulo() { return titulo; }
    public String getAutor() { return autor; }
    public boolean isPrestado() { return prestado; }
    public void prestar() { prestado = true; }
    public void devolver() { prestado = false; }
    public String getEstado() { return prestado ? "Prestado" : "Disponible"; }
}
