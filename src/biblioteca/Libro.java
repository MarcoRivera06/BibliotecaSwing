package biblioteca;

/** Representa un libro disponible en la biblioteca. */
public class Libro {
    private final int id;
    private final String titulo;
    private final String autor;
    private boolean prestado;

    public Libro(int id, String titulo, String autor) {
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        this.prestado = false;
    }

    public int getId() { 
        return id; 
    }
    public String getTitulo() { 
        return titulo;
     }
    public String getAutor() { 
        return autor; 
    }
    public boolean isPrestado() { 
        return prestado; 
    }
    public void prestar() { 
        prestado = true; 
    }
    public void devolver() { 
        prestado = false; 
    }
    public String getEstado() {
         return prestado ? "Prestado" : "Disponible"; 
        }
}
