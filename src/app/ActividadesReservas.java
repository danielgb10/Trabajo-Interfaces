package app;

import java.awt.BorderLayout;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

public class ActividadesReservas extends JPanel {
	
	// LABELS
	public JLabel lblSocio;
	public JLabel lblActividad;
	public JLabel lblDia;
	public JLabel lblNumPlazas;
	
	// CAMPOS
	public JComboBox<String> cmbSocio;
	public JComboBox<String> cmbActividades;
	public JComboBox<String> cmbFecha;
	public JComboBox<String> cmbPlazas;
	
	public JTable tabla2;
	public DefaultTableModel dtm2;
	public JScrollPane scroll2;
	
	public ActividadesReservas() {
		   JPanel panelActividad = new JPanel(new BorderLayout(10, 10));
		   panelActividad.setBorder(
	                BorderFactory.createEmptyBorder(15, 15, 15, 15));		
	        JPanel formulario = new JPanel(new GridLayout(4, 2, 8, 8));
		
		
		lblSocio = new JLabel("Socio existente:");
		lblActividad = new JLabel("Actividad:");
		lblDia = new JLabel("Dia:");
		lblNumPlazas = new JLabel("Número Plazas:");
		
		cmbSocio = new JComboBox<>();
		
		String[] actividades = {" ", "Yoga", "Spinning", "Pilates", "CrossFit"};
		cmbActividades = new JComboBox<>(actividades);
		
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
		
		//tabla
		String[] titulos = {
			    "Actividad",
			    "Aforo Máximo",
			    "Plazas Disponibles"
			};
		dtm2 = new DefaultTableModel(titulos, 0);

		dtm2.addRow(new Object[]{"Yoga", 20, 20});
		dtm2.addRow(new Object[]{"Spinning", 25, 25});
		dtm2.addRow(new Object[]{"Pilates", 18, 18});
		dtm2.addRow(new Object[]{"CrossFit", 15, 15});

		tabla2 = new JTable(dtm2);

		scroll2 = new JScrollPane(tabla2);

		panelActividad.add(formulario, BorderLayout.NORTH);
		panelActividad.add(scroll2, BorderLayout.CENTER);

		setLayout(new BorderLayout());
		add(panelActividad, BorderLayout.CENTER);

	}
	
	private void aforoReservas() {
		
	}
}
