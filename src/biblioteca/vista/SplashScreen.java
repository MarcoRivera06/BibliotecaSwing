package biblioteca.vista;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JProgressBar;
import javax.swing.SwingConstants;
import javax.swing.Timer;

/** Pantalla de bienvenida que se muestra antes de la ventana principal. */
public class SplashScreen extends VentanaBase {
    public SplashScreen(Runnable alTerminar) {
        super("Bienvenido", 480, 260);
        setUndecorated(true);
        getRootPane().setBorder(BorderFactory.createLineBorder(new Color(41, 128, 185), 3));
        JLabel titulo = new JLabel("BIBLIOTECA", SwingConstants.CENTER);
        titulo.setFont(new Font("SansSerif", Font.BOLD, 31));
        titulo.setForeground(Color.WHITE);
        titulo.setOpaque(true);
        titulo.setBackground(new Color(41, 128, 185));
        JLabel subtitulo = new JLabel("Sistema de gestión de libros", SwingConstants.CENTER);
        subtitulo.setFont(new Font("SansSerif", Font.PLAIN, 16));
        JProgressBar carga = new JProgressBar(0, 100);
        carga.setStringPainted(true);
        add(titulo, BorderLayout.NORTH);
        add(subtitulo, BorderLayout.CENTER);
        add(carga, BorderLayout.SOUTH);
        Timer temporizador = new Timer(35, null);
        temporizador.addActionListener(e -> {
            int valor = carga.getValue() + 2;
            carga.setValue(valor);
            if (valor >= 100) {
                temporizador.stop();
                dispose();
                alTerminar.run();
            }
        });
        temporizador.start();
    }
}
