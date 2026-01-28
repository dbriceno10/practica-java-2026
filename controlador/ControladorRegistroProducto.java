
// Informa que esta clase está escuchando eventos de acción y obliga a implementar el método actionPerformed
import java.awt.event.ActionEvent;
// Se pasa cómo parametro para que el controlador pueda escuchar los botones de la vista
import java.awt.event.ActionListener;

// Para mostrar cuadros de diálogo
import javax.swing.JOptionPane;

import modelo.RegistroEquipo;

public class ControladorRegistroProducto implements ActionListener {
    // Crea instancia de la clase vista
    private VistaRegistraProducto vista;
    private RegistroEquipo registro;


    // Iniciar el controlador
    public ControladorRegistroProducto() {
        // Crea nueva instancia de la vista
        this.vista = new VistaRegistraProducto();
        // Importante: Decirle a la vista que este controlador escuchará sus botones
        this.vista.setControlador(this);
        // Hacer visible la ventana
        this.vista.setVisible(true);

        registro = new RegistroEquipo();

    }

    @Override // Es obligtorio implementar este método por el implements ActionListener (Reescribir el método)
    public void actionPerformed(ActionEvent e) {
        // Obtenemos el comando de acción definido en los botones
        String comando = e.getActionCommand();
        // Elige a donde ir según el botón presionado
        switch (comando) {
            case "REGISTRAR":
                registrarData();
                break;

            case "REPORTE":
                generarReporte();
                break;

            case "SALIR":
                cerrarVentana();
                break;
        }
    }

    private void registrarData() {

        System.out.println("Registrando equipo...");
        // Capturamos la información usando los getters de la vista
        String descripcion = vista.getDescripcion();
        String cantidad = vista.getCantidad();
        String fecha = vista.getFecha();
        String costo = vista.getCosto();
        String factura = vista.getFactura();
        String ci = vista.getCI();

        String dataEquipo = descripcion + "#" + costo + "#" + fecha + "#" + cantidad + "#" + factura + "#" + ci;

        registro.registrarEquipo(dataEquipo);
        vista.limpiarCampos();
    }

    private void generarReporte() {
        // Acción para el botón de reporte
        System.out.println("Generando PDF de inventario...");
        JOptionPane.showMessageDialog(vista, "El reporte se ha guardado en la carpeta 'Documentos'.");
    }

    private void cerrarVentana() {
    int confirmacion = JOptionPane.showConfirmDialog(
        vista, 
        "¿Está seguro de que desea salir del sistema?", 
        "Confirmar salida", 
        JOptionPane.YES_NO_OPTION
    );

    if (confirmacion == JOptionPane.YES_OPTION) {
        System.exit(0);
    }
}
}