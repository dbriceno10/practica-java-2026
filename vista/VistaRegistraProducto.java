
import javax.swing.*; // para componentes gráficos como JFrame, JPanel, JButton, JTextField, JLabel
import java.awt.*; // para diseños (layouts) y componentes gráficos como gridlayout, flowlayout
import java.awt.event.ActionListener; // para manejar eventos de botones

public class VistaRegistraProducto extends JFrame {
    // Campos de texto para ingresar datos
    private JTextField descripcionField, cantidadField, costoField, facturaField, ciField;
    private JTextField diaField, mesField, anioField;
    // Botones
    private JButton registrarBtn, reporteBtn, salirBtn;

    // Constructor
    public VistaRegistraProducto() {
        setTitle("Registro de Equipos"); 
        // Tamaño de la ventana
        setSize(500, 400);
        // Cerrar solo esta ventana al hacer clic en la 'X'
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        // Centrar la ventana en la pantalla

        setLocationRelativeTo(null);
        

        // Panel principal
        JPanel panel = new JPanel();
        // Layout vertical para organizar los elementos (de arriba a abajo/ lista)
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        // Espaciado alrededor del panel / entre el panel y la ventana
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Título
        agregarTitulo(panel);
        // Campos de entrada
        agregarCampos(panel);
        // Botones
        agregarBotones(panel);

        add(panel);
    }

    private void agregarTitulo(JPanel panel) {
        JLabel titleLabel = new JLabel("Ingrese data del equipo:");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(titleLabel);
        panel.add(Box.createRigidArea(new Dimension(0, 20)));

    }


    private void agregarCampos(JPanel panel) {
        // hace que el panel sea cómo una cuadrícula (6 filas, 2 columnas, espacio horizontal 10, espacio vertical 10)
        JPanel formPanel = new JPanel(new GridLayout(6, 2, 10, 10));
        
        // Componentes de cada campo
        descripcionField = new JTextField();
        cantidadField = new JTextField();
        costoField = new JTextField();
        facturaField = new JTextField();
        ciField = new JTextField();
        
        // Los componentes se acomodan de izquierda a derecha y de arriba a abajo, por eso se crea un panel especial para la fecha
        diaField = new JTextField(2);
        mesField = new JTextField(2);
        anioField = new JTextField(4);
        JPanel fechaPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 2, 0));
        fechaPanel.add(diaField); fechaPanel.add(new JLabel("/"));
        fechaPanel.add(mesField); fechaPanel.add(new JLabel("/"));
        fechaPanel.add(anioField);

        // Agregar los componentes al formulario
        //       Columna 1                ------>                Columna 2
        formPanel.add(new JLabel("Descripción:")); formPanel.add(descripcionField);
        formPanel.add(new JLabel("Cantidad:")); formPanel.add(cantidadField);
        formPanel.add(new JLabel("Costo (Bs.):")); formPanel.add(costoField);
        formPanel.add(new JLabel("Fecha (D/M/A):")); formPanel.add(fechaPanel);
        formPanel.add(new JLabel("Nro. Factura:")); formPanel.add(facturaField);
        formPanel.add(new JLabel("C.I. Responsable:")); formPanel.add(ciField);

        panel.add(formPanel);
        // Espacio después del formulario
        panel.add(Box.createRigidArea(new Dimension(0, 20)));
    }

    private void agregarBotones(JPanel panel) {

        // para colocar los componentes uno a lado del otro
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        
        registrarBtn = new JButton("Registrar data");
        reporteBtn = new JButton("Generar Reporte");
        salirBtn = new JButton("Salir");

    
        buttonPanel.add(salirBtn);
        buttonPanel.add(registrarBtn);
        buttonPanel.add(reporteBtn);
        
        panel.add(buttonPanel);
    }

    // Método para conectar el controlador
    public void setControlador(ActionListener controlador) {
    // 1. Conectamos el botón al controlador
    registrarBtn.addActionListener(controlador);
    // 2. Le ponemos la 'etiqueta' que el switch del controlador espera
    registrarBtn.setActionCommand("REGISTRAR");

    reporteBtn.addActionListener(controlador);
    reporteBtn.setActionCommand("REPORTE");

    salirBtn.addActionListener(controlador);
    salirBtn.setActionCommand("SALIR");
}

    // Getters para que el controlador lea la información
    public String getDescripcion() { return descripcionField.getText(); }
    public String getCantidad() { return cantidadField.getText(); }
    public String getFecha() { 
        return diaField.getText() + "/" + mesField.getText() + "/" + anioField.getText(); 
    }
    public String getCosto() { return costoField.getText(); }
    public String getFactura() { return facturaField.getText(); }
    public String getCI() { return ciField.getText(); }
    
    public void limpiarCampos() {
        descripcionField.setText("");
        cantidadField.setText("");
        costoField.setText("");
        facturaField.setText("");
        ciField.setText("");
        diaField.setText("");
        mesField.setText("");
        anioField.setText("");
    }
}