package biblioteca;

import biblioteca.vista.SplashScreen;
import biblioteca.vista.VentanaBiblioteca;
import javax.swing.SwingUtilities;

public class BibliotecaApp {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new SplashScreen(
                () -> new VentanaBiblioteca().setVisible(true)).setVisible(true));
    }
}
