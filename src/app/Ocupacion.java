package app;

import java.awt.BorderLayout;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JPanel;

public class Ocupacion extends JPanel {
	
	public Ocupacion() {
		JPanel panelOcupanion = new JPanel(new BorderLayout(10, 10));
		panelOcupanion.setBorder(
	                BorderFactory.createEmptyBorder(15, 15, 15, 15));		
	        JPanel formulario = new JPanel(new GridLayout(4, 2, 8, 8));
	}
}
