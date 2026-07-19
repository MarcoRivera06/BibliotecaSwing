package biblioteca.vista;

import javax.swing.JFrame;

/** Clase padre común para las ventanas de la aplicación. */
public abstract class VentanaBase extends JFrame {
    protected VentanaBase(String titulo, int ancho, int alto) {
        setTitle(titulo);
        setSize(ancho, alto);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
