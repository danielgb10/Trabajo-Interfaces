package app;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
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
import javax.swing.SwingConstants;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableModel;

public class GestionSocios extends JPanel {

    // LABELS
	public JLabel lblTitulo;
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
    
    private ActividadesReservas actividades; // referencia a la pestaña de Actividades y Reservas para compartir socios


    public GestionSocios(ActividadesReservas actividades) {
    	this.actividades = actividades;
        
        //panel principal
        JPanel panelSocios = new JPanel(new BorderLayout(10, 10));
        panelSocios.setBorder(
                BorderFactory.createEmptyBorder(15, 15, 15, 15));
        JPanel panelSuperior = new JPanel(new BorderLayout());
        
        //formulario        
        JPanel formulario = new JPanel(new GridLayout(5, 2, 8, 8));
        panelSocios.setBackground(Color.LIGHT_GRAY);
        formulario.setBackground(Color.LIGHT_GRAY);
        formulario.setBorder(BorderFactory.createTitledBorder("Datos del Socio"));
        
        lblTitulo = new JLabel("Gestión de Socios");
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 24));
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(15, 0, 15, 0));
        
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
        JPanel panelBotones = new JPanel(new GridLayout(1, 3, 10, 10));

        altaSocio = new JButton("ALTA SOCIO");
        modificarSocio = new JButton("MODIFICAR SOCIO");
        eliminarSocio = new JButton("ELIMINAR SOCIO");

        panelBotones.add(altaSocio);
        panelBotones.add(modificarSocio);
        panelBotones.add(eliminarSocio);        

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

        panelSuperior.add(lblTitulo, BorderLayout.NORTH);
        panelSuperior.add(formulario, BorderLayout.CENTER);

        panelSocios.add(panelSuperior, BorderLayout.NORTH);
        panelSocios.add(scroll, BorderLayout.CENTER);
        panelSocios.add(panelBotones, BorderLayout.SOUTH);     
        
        setLayout(new BorderLayout());
        add(panelSocios, BorderLayout.CENTER);
        
        //acción botón alta socio
        altaSocio.addActionListener(new ActionListener() {
        	
			@Override
			public void actionPerformed(ActionEvent e) {
				annadirSocios();
			}
		});
        
        tabla.getSelectionModel().addListSelectionListener( // permite cargar los datos del socio seleccionado en el formulario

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
    
    	// comprueba que el campo nombre no esté vacío
	    private boolean validarFormulario() {
	    	String nombre = txtNombre.getText();
	    	
	    	if(nombre.isEmpty()) {
	    		mostrarAviso("Escriba el nombre del socio");
	    		txtNombre.requestFocusInWindow();
	    		return false;
	    	}
	    	return true;
	    }
	    
	    private int leerTelefono() {
	    	int numeros = Integer.parseInt(txtTelefono.getText().trim());
	    	
	    	return numeros;
	    }
	    
	    private void annadirSocios() {
	    	if(!validarFormulario()) {
	    		return;
	    	}
	    	if(!camposNumericos()) {
	    		return;
	    	}
	    	
	    	String nombre = txtNombre.getText().trim();
	    	String apellidos = txtApellidos.getText().trim();
	    	int telefono = Integer.parseInt(txtTelefono.getText().trim());
	    	int edad = Integer.parseInt(txtEdad.getText().trim());
	    	String tipo = cmbTipo.getSelectedItem().toString();
	    	
	    	dtm.addRow(new Object[] {nombre, apellidos, telefono, edad, tipo});
	    	
	    	actividades.cmbSocio.addItem(nombre + " " + apellidos); //añadir el socio al desplegable de la pestaña Actividades y Reservas

	    }
	    
	    //modifica la información del socio seleccionado en la tabla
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
	    	int edad = Integer.parseInt(txtEdad.getText().trim());
	    	String tipo = cmbTipo.getSelectedItem().toString();
	    	
	    	// obtiene el nombre almacenado en la columna de la fila seleccionada
	    	dtm.setValueAt(nombre, fila, 0);
	    	dtm.setValueAt(apellidos, fila, 1);
	    	dtm.setValueAt(telefono, fila, 2);
	    	dtm.setValueAt(edad, fila, 3);
	    	dtm.setValueAt(tipo, fila, 4);
	    }
	    
	    //elimina un socio tras confirmar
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
	    	
	    	tabla.clearSelection();
	    	
	    	txtNombre.setText("");
	    	txtApellidos.setText("");
	    	txtTelefono.setText("");
	    	txtEdad.setText("");
	    	cmbTipo.setSelectedIndex(0);
	    	txtNombre.requestFocusInWindow(); // para que txtNombre reciba el foco del teclado
	    }
	    
	   //carga en el formulario los datos de la fila seleccionada
	    private void cargarSocioSeleccionado() {
	    	int fila = tabla.getSelectedRow();
	    	
	    	if(fila == -1) {
	    		return;
	    	}
	    	
	    	txtNombre.setText(dtm.getValueAt(fila, 0).toString());
	    	txtApellidos.setText(dtm.getValueAt(fila, 1).toString());
	    	txtTelefono.setText(dtm.getValueAt(fila, 2).toString());
	    	txtEdad.setText(dtm.getValueAt(fila, 3).toString());
	    	cmbTipo.setSelectedItem(dtm.getValueAt(fila, 4));
	    }
	    
	    private boolean camposNumericos() {
	    	try {
	    		Integer.parseInt(txtTelefono.getText().trim());
	    		Integer.parseInt(txtEdad.getText().trim());
	    	} catch (NumberFormatException e) {
				mostrarAviso("Teléfono y edad deben contener únicamente números");
				return false;
	    	}
	    	return true;
	    }
	    
	    //muestra mensajes informativos y de validación al usuario
	    private void mostrarAviso(String mensaje) {
	    	JOptionPane.showMessageDialog(this, mensaje, "Aviso", JOptionPane.INFORMATION_MESSAGE);
	    }
	    

}