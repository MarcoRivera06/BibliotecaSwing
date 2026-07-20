package biblioteca.servicio;

import biblioteca.modelo.Libro;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class GestorEscaneo {
    private JTextField txtEscaner;
    private JTable tablaLibros;
    // Agregamos una referencia al servicio real de la biblioteca
    private BibliotecaServicio servicio; 

    // Actualizamos el constructor para recibir el servicio
    public GestorEscaneo(JTextField txtEscaner, JTable tablaLibros, BibliotecaServicio servicio) {
        this.txtEscaner = txtEscaner;
        this.tablaLibros = tablaLibros;
        this.servicio = servicio;
    }

    public void ejecutarBusqueda() {
        String codigoLeido = txtEscaner.getText().trim();

        if (codigoLeido.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Por favor, escanea o ingresa un código primero.", "Campo vacío", JOptionPane.WARNING_MESSAGE);
            txtEscaner.requestFocusInWindow();
            return;
        }

        // CORRECCIÓN: Buscamos de verdad usando tu servicio y tu Stream de libros
        Libro libroEncontrado = servicio.buscarPorCodigo(codigoLeido);

        if (libroEncontrado != null) { 
            DefaultTableModel modelo = (DefaultTableModel) tablaLibros.getModel();
            modelo.setRowCount(0); // Limpia la tabla para mostrar solo el resultado
            
            modelo.addRow(new Object[]{
                libroEncontrado.getId(), 
                libroEncontrado.getCodigoBarras(), 
                libroEncontrado.getTitulo(), 
                libroEncontrado.getAutor(), 
                libroEncontrado.getEstado()
            });
        } else {
            JOptionPane.showMessageDialog(null, "El libro con código " + codigoLeido + " no está registrado.", "No encontrado", JOptionPane.ERROR_MESSAGE);
        }

        // Limpiamos y reenfocamos de forma autónoma
        txtEscaner.setText("");
        txtEscaner.requestFocusInWindow();
    }
}
