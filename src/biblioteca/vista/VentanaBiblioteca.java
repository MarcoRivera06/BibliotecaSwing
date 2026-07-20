package biblioteca.vista;

import biblioteca.modelo.Libro;
import biblioteca.servicio.BibliotecaServicio;
import biblioteca.servicio.GestorEscaneo;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;

/** Ventana principal; hereda la configuración común de VentanaBase. */
public class VentanaBiblioteca extends VentanaBase {
    private final BibliotecaServicio servicio = new BibliotecaServicio();
    private final JTextField codigo = new JTextField(13);
    private final JTextField titulo = new JTextField(16);
    private final JTextField autor = new JTextField(16);
    private final JTextField buscar = new JTextField(14);
    private final DefaultTableModel modelo = new DefaultTableModel(
            new String[]{"ID", "Código", "Título", "Autor", "Estado"}, 0) {
        @Override public boolean isCellEditable(int fila, int columna) { return false; }
    };
    private final JTable tabla = new JTable(modelo);
    
    // Módulo independiente de escaneo conectado a esta ventana
    private final GestorEscaneo gestorEscaneo;

    public VentanaBiblioteca() {
        super("Biblioteca - Gestión de libros", 950, 540);
        
        // Inicializamos el módulo modular pasándole los tres componentes reales
        this.gestorEscaneo = new GestorEscaneo(buscar, tabla, servicio);
        
        construirInterfaz();
        actualizarTabla();
        
        // Escucha automática cuando el celular o teclado envía un ENTER en la caja "buscar"
        buscar.addActionListener(e -> gestorEscaneo.ejecutarBusqueda());
        
        // Pone el cursor parpadeando automáticamente al iniciar la aplicación
        buscar.requestFocusInWindow();
    }

    private void construirInterfaz() {
        setLayout(new BorderLayout(10, 10));
        getRootPane().setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        
        JLabel encabezado = new JLabel("BIBLIOTECA", SwingConstants.CENTER);
        encabezado.setFont(new Font("SansSerif", Font.BOLD, 25));
        encabezado.setOpaque(true); 
        encabezado.setBackground(new Color(41, 128, 185));
        encabezado.setForeground(Color.WHITE); 
        encabezado.setBorder(BorderFactory.createEmptyBorder(12, 8, 12, 8));
        add(encabezado, BorderLayout.NORTH);
        
        tabla.setRowHeight(25); 
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        add(new JScrollPane(tabla), BorderLayout.CENTER);
        
        JPanel abajo = new JPanel(new BorderLayout());
        abajo.setBorder(BorderFactory.createTitledBorder("Operaciones"));
        
        JPanel datos = new JPanel(new FlowLayout(FlowLayout.LEFT));
        datos.add(new JLabel("Código:")); datos.add(codigo);
        datos.add(new JLabel("Título:")); datos.add(titulo);
        datos.add(new JLabel("Autor:")); datos.add(autor);
        
        JButton agregar = new JButton("Agregar"); 
        agregar.addActionListener(e -> agregarLibro()); 
        datos.add(agregar);
        abajo.add(datos, BorderLayout.NORTH);
        
        JPanel botones = new JPanel(new FlowLayout(FlowLayout.LEFT));
        botones.add(boton("Prestar", e -> cambiarPrestamo(true)));
        botones.add(boton("Devolver", e -> cambiarPrestamo(false)));
        botones.add(boton("Eliminar", e -> eliminarLibro()));
        
        botones.add(new JLabel("Buscar/escáner:")); 
        botones.add(buscar);
        
        // Botón físico conectado al comportamiento del módulo modular
        botones.add(boton("Buscar", e -> gestorEscaneo.ejecutarBusqueda()));
        
        botones.add(boton("Todos", e -> { buscar.setText(""); actualizarTabla(); }));
        
        abajo.add(botones, BorderLayout.CENTER); 
        add(abajo, BorderLayout.SOUTH);
    }

    private JButton boton(String texto, java.awt.event.ActionListener accion) { 
        JButton b = new JButton(texto); 
        b.addActionListener(accion); 
        return b; 
    }
    
    private void agregarLibro() {
        if (codigo.getText().trim().isEmpty() || titulo.getText().trim().isEmpty() || autor.getText().trim().isEmpty()) { 
            aviso("Completa código, título y autor."); 
            return; 
        }
        if (servicio.buscarPorCodigo(codigo.getText()) != null) { 
            aviso("Ese código ya existe."); 
            return; 
        }
        servicio.agregarLibro(codigo.getText().trim(), titulo.getText().trim(), autor.getText().trim());
        codigo.setText(""); titulo.setText(""); autor.setText(""); 
        actualizarTabla();
    }
    
    private Libro seleccionado() { 
        int f = tabla.getSelectedRow(); 
        if (f < 0) { 
            aviso("Selecciona un libro."); 
            return null; 
        } 
        return servicio.buscarPorId((int) modelo.getValueAt(f, 0)); 
    }
    
    private void cambiarPrestamo(boolean prestar) { 
        Libro l = seleccionado(); 
        if (l == null) return; 
        if (prestar) l.prestar(); else l.devolver(); 
        actualizarTabla(); 
    }
    
    private void eliminarLibro() { 
        Libro l = seleccionado(); 
        if (l != null && JOptionPane.showConfirmDialog(this, "¿Eliminar '" + l.getTitulo() + "'?", "Confirmar", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) { 
            servicio.eliminar(l); 
            actualizarTabla(); 
        } 
    }
    
    private void actualizarTabla() { 
        modelo.setRowCount(0); 
        for (Libro l : servicio.buscar(buscar.getText())) {
            modelo.addRow(new Object[]{l.getId(), l.getCodigoBarras(), l.getTitulo(), l.getAutor(), l.getEstado()});
        }
    }
    
    private void aviso(String texto) { 
        JOptionPane.showMessageDialog(this, texto, "Biblioteca", JOptionPane.INFORMATION_MESSAGE); 
    }
}