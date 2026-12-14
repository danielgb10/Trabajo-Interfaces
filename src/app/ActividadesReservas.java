package app;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;

public class ActividadesReservas extends JPanel {
	
	//labels
	public JLabel lblTitulo;
	public JLabel lblSocio;
	public JLabel lblActividad;
	public JLabel lblDia;
	public JLabel lblNumPlazas;
	
	//campos
	public JComboBox<String> cmbSocio;
	public JComboBox<String> cmbActividades;
	public JComboBox<String> cmbFecha;
	public JComboBox<String> cmbPlazas;
	
	//tabla
	public JTable tablaActividades;
	public JTable tablaReservas;
	public DefaultTableModel dtmActividades;
	public DefaultTableModel dtmReservas;
	
	public Graficas graficas;
	private int[] reservasActividad = {0,0,0,0};

	public JButton btnNuevaReservar;
	public JButton btnEliminarReserva;
	
	public ActividadesReservas(Graficas graficas) {
		this.graficas = graficas; //guarda la referencia a la ventana de gráficas

		JPanel panelActividad = new JPanel(new BorderLayout(10, 10));
		   panelActividad.setBorder(
	                BorderFactory.createEmptyBorder(15, 15, 15, 15));		
	        JPanel formulario = new JPanel(new GridLayout(5, 2, 8, 8));
	         panelActividad.setBackground(Color.LIGHT_GRAY);
	         formulario.setBackground(Color.LIGHT_GRAY);
	 		JPanel panelSuperior = new JPanel(new BorderLayout());
		
	    lblTitulo = new JLabel("Gestión de Actividades y Reservas");
	    lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
	    lblTitulo.setFont(new Font("Arial", Font.BOLD, 24));	
	    lblTitulo.setBorder(BorderFactory.createEmptyBorder(5, 0, 15, 0));

	    lblSocio = new JLabel("Socio existente:");
		lblActividad = new JLabel("Actividad:");
		lblDia = new JLabel("Dia:");
		lblNumPlazas = new JLabel("Número Plazas:");
		btnNuevaReservar = new JButton("Reservar");
		btnEliminarReserva = new JButton("Eliminar");
		tablaReservas = new JTable();
		
		cmbSocio = new JComboBox<>();
		
		//desplegable con las actividades disponibles
		String[] actividades = {" ", "Yoga", "Spinning", "Pilates", "CrossFit"};
		cmbActividades = new JComboBox<>(actividades);
		
        //desplegable con los días disponibles
		String[] dias = {
				" ",
				"Lunes",
				"Martes",
				"Miércoles",
				"Jueves",
				"Viernes",
				"Sábado",
				"Domingo"
		};
		cmbFecha = new JComboBox<String>(dias);
		
		String[] plazas = {" ", "1", "2", "3", "4", "5", "6", "7"};
		cmbPlazas = new JComboBox<>(plazas);		
		
		formulario.add(lblSocio);
		formulario.add(cmbSocio);
		
		formulario.add(lblActividad);
		formulario.add(cmbActividades);
		
		formulario.add(lblDia);
		formulario.add(cmbFecha);
		
		formulario.add(lblNumPlazas);
		formulario.add(cmbPlazas);
		
		formulario.add(btnNuevaReservar);
		formulario.add(btnEliminarReserva);
		
		// TABLA ACTIVIDADES
		String[] titulos = {
		        "Actividad",
		        "Aforo Máximo",
		        "Plazas Disponibles"
		};

        //tabla que almacena las actividades con su aforo
		dtmActividades = new DefaultTableModel(titulos, 0);

        //carga inicial del aforo de cada actividad
		dtmActividades.addRow(new Object[]{"Yoga", 20, 20});
		dtmActividades.addRow(new Object[]{"Spinning", 25, 25});
		dtmActividades.addRow(new Object[]{"Pilates", 18, 18});
		dtmActividades.addRow(new Object[]{"CrossFit", 15, 15});

		tablaActividades = new JTable(dtmActividades);

		JScrollPane scrollActividades = new JScrollPane(tablaActividades);

		// TABLA RESERVAS
		String[] titulosReservas = {
		        "Socio",
		        "Actividad",
		        "Día",
		        "Número Plazas"
		};

        // tabla donde se guardan las reservas realizadas
		dtmReservas = new DefaultTableModel(titulosReservas, 0);

		tablaReservas = new JTable(dtmReservas);

		JScrollPane scrollReservas = new JScrollPane(tablaReservas);

		// PANEL CON LAS DOS TABLAS
		JPanel panelTablas = new JPanel(new GridLayout(2,1,5,5));

		panelTablas.add(scrollActividades);
		panelTablas.add(scrollReservas);


		panelSuperior.add(lblTitulo, BorderLayout.NORTH);
		panelSuperior.add(formulario, BorderLayout.CENTER);

		panelActividad.add(panelSuperior, BorderLayout.NORTH);
		panelActividad.add(panelTablas, BorderLayout.CENTER);
		
		setLayout(new BorderLayout());
		add(panelActividad, BorderLayout.CENTER);
		
		btnNuevaReservar.addActionListener(new ActionListener() {

		    @Override
		    public void actionPerformed(ActionEvent e) {
                //validación de campos obligatorios

		        if (cmbSocio.getSelectedItem() == null) {
		            mostrarAviso("Selecciona un socio");
		            return;
		        }

		        if (cmbActividades.getSelectedIndex() == 0) {
		        	mostrarAviso("Selecciona una actividad");
		            return;
		        }

		        if (cmbFecha.getSelectedIndex() == 0) {
		            mostrarAviso("Selecciona una fecha");
		            return;
		        }

		        if (cmbPlazas.getSelectedIndex() == 0) {
		        	mostrarAviso("Selecciona un número de plazas");
		            return;
		        }
		        
                //obtiene la actividad seleccionada
		        int fila = cmbActividades.getSelectedIndex() - 1;
                
		        //número de plazas solicitadas
		        int plazas = Integer.parseInt(
		                cmbPlazas.getSelectedItem().toString());
                
		        //calcula las plazas disponibles actualmente
		        int disponibles = Integer.parseInt(
		                dtmActividades.getValueAt(fila, 2).toString());

                //control de aforo máximo
		        if (plazas > disponibles) {
		        	mostrarAviso("No hay plazas suficientes");
		            return;
		        }

                //actualiza las plazas libres
		        disponibles -= plazas;

		        dtmActividades.setValueAt(disponibles, fila, 2);

                //guarda la reserva en la tabla
		        dtmReservas.addRow(new Object[] {
		                cmbSocio.getSelectedItem(),
		                cmbActividades.getSelectedItem(),
		                cmbFecha.getSelectedItem(),
		                plazas
		        });

                //actualiza los datos de la gráfica
		        reservasActividad[fila] += plazas;

		        graficas.actualizarGrafica(reservasActividad);

		        JOptionPane.showMessageDialog(ActividadesReservas.this, "Reserva realizada correctamente");
		    }
		});
		
		btnEliminarReserva.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				eliminarReserva();
			}
		});
	}
	
    private void annadirReservas() {
    	String socio = cmbSocio.toString();
    	String actividad = cmbActividades.toString();
    	String fecha = cmbFecha.toString();
    	String plazas = cmbPlazas.toString();

    	dtmActividades.addRow(new Object[] {socio, actividad, fecha, plazas});

    }
	
    //elimina una reserva y devuelve las plazas al aforo disponible
    private void eliminarReserva() {

        int fila = tablaReservas.getSelectedRow();

        if (fila == -1) {
            mostrarAviso("Seleccione una reserva para eliminarla.");
            return;
        }
        
        String socio = (String) dtmReservas.getValueAt(fila, 0);
        String actividad = (String) dtmReservas.getValueAt(fila, 1);

        int plazas = Integer.parseInt(dtmReservas.getValueAt(fila, 3).toString());

        int respuesta = JOptionPane.showConfirmDialog(
        		this, "¿Quieres eliminar a " + socio + " - " + actividad + "?", "Confirmar eliminación", JOptionPane.YES_NO_OPTION);

        if (respuesta == JOptionPane.YES_OPTION) {

            int indiceActividad = -1;

            if (actividad.equals("Yoga")) {
                indiceActividad = 0;
            } else if (actividad.equals("Spinning")) {
                indiceActividad = 1;
            } else if (actividad.equals("Pilates")) {
                indiceActividad = 2;
            } else if (actividad.equals("CrossFit")) {
                indiceActividad = 3;
            }

            if (indiceActividad != -1) {
            	
                //restar del gráfico
                reservasActividad[indiceActividad] -= plazas;

                //devolver plazas disponibles
                int disponibles = Integer.parseInt(
                        dtmActividades.getValueAt(indiceActividad, 2).toString());

                dtmActividades.setValueAt(disponibles + plazas, indiceActividad,2);

                //actualizar gráfica
                graficas.actualizarGrafica(reservasActividad);
            }

            dtmReservas.removeRow(fila);
        }

        tablaReservas.clearSelection();

        cmbSocio.setSelectedIndex(-1);
        cmbActividades.setSelectedIndex(0);
        cmbFecha.setSelectedIndex(0);
        cmbPlazas.setSelectedIndex(0);
    }
    
    //muestra mensajes informativos y de validación al usuario
	  private void mostrarAviso(String mensaje) {
	    	JOptionPane.showMessageDialog(this, mensaje, "Aviso", JOptionPane.INFORMATION_MESSAGE);
	  }
	
	

}
