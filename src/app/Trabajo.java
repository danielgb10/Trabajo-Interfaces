package app;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.Window;
import java.awt.event.ActionEvent;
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
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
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

        //panel principal
        JPanel panelSocios = new JPanel(new BorderLayout(10, 10));
        panelSocios.setBorder(
                BorderFactory.createEmptyBorder(15, 15, 15, 15));

        //formulario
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

        //botones
        JPanel panelBotones = new JPanel(new GridLayout(2, 2, 8, 8));

        altaSocio = new JButton("ALTA SOCIO");
        modificarSocio = new JButton("MODIFICAR SOCIO");
        eliminarSocio = new JButton("ELIMINAR SOCIO");

        panelBotones.add(altaSocio);
        panelBotones.add(modificarSocio);
        panelBotones.add(eliminarSocio);
        panelBotones.add(new JLabel());
        

        //tabla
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

        //pestañas
        JTabbedPane pestanas = new JTabbedPane();

        pestanas.addTab("Gestión de Socios", panelSocios);
        pestanas.addTab("Actividades y Reservas", new JPanel());
        pestanas.addTab("Gráficas", new JPanel());

        add(pestanas);
        
        
        //acción botón alta socio
        altaSocio.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				annadirSocios();
				
			}
		});
        
        tabla.getSelectionModel().addListSelectionListener(
        		new ListSelectionListener() {
					
					@Override
					public void valueChanged(ListSelectionEvent e) {
						if(!e.getValueIsAdjusting()) {
							cargarSocioSeleccionado();
						}
						
					}
				});
        
        //acción botón modificar socio
        modificarSocio.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				modificarSocio();
				
			}
		});
        
        //acción botón eliminar socio
        eliminarSocio.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				eliminarSocio();
				
			}
		});
        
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
	    	
	    	dtm.addRow(new Object[] {nombre, apellidos, telefono, edad, tipo});
	    }
	    
	    private void modificarSocio() {
	    	int fila = tabla.getSelectedRow();
	    	
	    	if(fila == -1) {
	    		mostrarAviso("Selecciona un socio que quieras modificar.");
	    		return;
	    	}
	    	
	    	if(!validarFormulario()) {
	    		return;
	    	}
	    	
	    	String nombre = txtNombre.getText().trim();
	    	String apellidos = txtApellidos.getText().trim();
	    	int telefono = Integer.parseInt(txtTelefono.getText().trim());
	    	int edad = Integer.parseInt(txtTelefono.getText().trim());
	    	String tipo = cmbTipo.getActionCommand();
	    	
	    	dtm.setValueAt(nombre, fila, 0);
	    	dtm.setValueAt(apellidos, fila, 1);
	    	dtm.setValueAt(telefono, fila, 2);
	    	dtm.setValueAt(edad, fila, 3);
	    	dtm.setValueAt(tipo, fila, 4);
	    }
	    
	    private void eliminarSocio() {
	    	int fila = tabla.getSelectedRow();
	    	
	    	if(fila == -1) {
	    		mostrarAviso("Selecciona el socio que quieres eliminar");
	    		return;
	    	}
	    	String nombre = dtm.getValueAt(fila, 0).toString();
	    	String apellidos = dtm.getValueAt(fila, 1).toString();

	    	int respuesta = JOptionPane.showConfirmDialog(this, "¿Quieres eliminar a " + nombre + " " + apellidos + "?", "Confirmar eliminación", JOptionPane.YES_NO_OPTION);
	    	
	    	if(respuesta == JOptionPane.YES_OPTION) {
	    		dtm.removeRow(fila);
	    	}
	    }
	    
	    private void cargarSocioSeleccionado() {
	    	int fila = tabla.getSelectedRow();
	    	
	    	txtNombre.setText(dtm.getValueAt(fila, 0).toString());
	    	txtApellidos.setText(dtm.getValueAt(fila, 1).toString());
	    	txtTelefono.setText(dtm.getValueAt(fila, 2).toString());
	    	txtEdad.setText(dtm.getValueAt(fila, 3).toString());
	    	cmbTipo.setSelectedItem(dtm.getValueAt(fila, 4));

	    }
	    
	    private void mostrarAviso(String mensaje) {
	    	JOptionPane.showMessageDialog(this, mensaje, "Aviso", JOptionPane.INFORMATION_MESSAGE);
	    }

    public static void main(String[] args) {

        Trabajo ventana = new Trabajo();
        ventana.setVisible(true);

    }
}