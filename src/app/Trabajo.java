package app;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.Window;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

public class Trabajo extends JFrame {

    // LABELS
    public JLabel lblNombre;
    public JLabel lblApellidos;
    public JLabel lblTelefono;
    public JLabel lblEdad;
    public JLabel lblTipoCuenta;

    // CAMPOS
    public JTextField txtNombre;
    public JTextField txtApellidos;
    public JTextField txtTelefono;
    public JTextField txtEdad;
    public JComboBox<String> cmbTipo;

    // BOTONES
    public JButton altaSocio;
    public JButton modificarSocio;
    public JButton eliminarSocio;

    // TABLA
    public DefaultTableModel dtm;
    public JTable tabla;
    public JScrollPane scroll;

    public Trabajo() {

        setTitle("SPORTGIL");
        setSize(900, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // PANEL PRINCIPAL
        JPanel panelSocios = new JPanel(new BorderLayout(10, 10));
        panelSocios.setBorder(
                BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // FORMULARIO
        JPanel formulario = new JPanel(new GridLayout(5, 2, 8, 8));

        lblNombre = new JLabel("Nombre:");
        lblApellidos = new JLabel("Apellidos:");
        lblTelefono = new JLabel("Teléfono:");
        lblEdad = new JLabel("Edad:");
        lblTipoCuenta = new JLabel("Tipo de Cuenta:");

        txtNombre = new JTextField();
        txtApellidos = new JTextField();
        txtTelefono = new JTextField();
        txtEdad = new JTextField();

        String[] tipo = {" ", "Básica", "Completa", "Estudiante"};

        cmbTipo = new JComboBox<>(tipo);

        formulario.add(lblNombre);
        formulario.add(txtNombre);

        formulario.add(lblApellidos);
        formulario.add(txtApellidos);

        formulario.add(lblTelefono);
        formulario.add(txtTelefono);

        formulario.add(lblEdad);
        formulario.add(txtEdad);

        formulario.add(lblTipoCuenta);
        formulario.add(cmbTipo);

        // BOTONES
        JPanel panelBotones = new JPanel(new GridLayout(2, 2, 8, 8));

        altaSocio = new JButton("ALTA SOCIO");
        modificarSocio = new JButton("MODIFICAR SOCIO");
        eliminarSocio = new JButton("ELIMINAR SOCIO");

        panelBotones.add(altaSocio);
        panelBotones.add(modificarSocio);
        panelBotones.add(eliminarSocio);
        panelBotones.add(new JLabel());
        

        // TABLA
        String[] titulos = {
                "Nombre",
                "Apellidos",
                "Teléfono",
                "Edad",
                "Tipo de Cuenta"
        };

        dtm = new DefaultTableModel(titulos, 0);
        tabla = new JTable(dtm);

        scroll = new JScrollPane(tabla);

        dtm.addRow(new Object[] {
                "Daniel",
                "Gil",
                "600123123",
                "20",
                "Completa"
        });
        


        panelSocios.add(formulario, BorderLayout.NORTH);
        panelSocios.add(scroll, BorderLayout.CENTER);
        panelSocios.add(panelBotones, BorderLayout.SOUTH);

        // PESTAÑAS
        JTabbedPane pestanas = new JTabbedPane();

        pestanas.addTab("Gestión de Socios", panelSocios);
        pestanas.addTab("Actividades y Reservas", new JPanel());
        pestanas.addTab("Gráficas", new JPanel());

        add(pestanas);
        
		}
    
	    private boolean validarFormulario() {
	    	String nombre = txtNombre.getText();
	    	
	    	if(nombre.isEmpty()) {
	    		JOptionPane.showMessageDialog(null, "Escriba el nombre del socio",
	    				"Aviso", JOptionPane.INFORMATION_MESSAGE);
	    		txtNombre.requestFocusInWindow();
	    		return false;
	    	}
	    	return true;
	    }
	    
	    private void annadirSocios() {
	    	if(!validarFormulario()) {
	    		return;
	    	}
	    	
	    	String nombre = txtNombre.getText().trim();
	    	String apellidos = txtApellidos.getText().trim();
	    	String telefono = txtTelefono.getText().trim();
	    	String edad = txtEdad.getText().trim();
	    	String tipo = cmbTipo.getActionCommand();
	    
	    }

    public static void main(String[] args) {

        Trabajo ventana = new Trabajo();
        ventana.setVisible(true);

    }
}