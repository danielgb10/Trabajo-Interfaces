package app;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class Graficas extends JPanel {
	     
	public JLabel lblTitulo;

    private String[] actividades;
    private int[] reservas;

    public Graficas() {
    	lblTitulo = new JLabel("RANKING RESERVAS");
    	lblTitulo.setHorizontalAlignment(JLabel.CENTER);
    	lblTitulo.setFont(new Font("Arial", Font.BOLD, 22));
    	lblTitulo.setBorder(BorderFactory.createEmptyBorder(20, 0, 0, 0));

        actividades = new String[]{"Yoga", "Spinning", "Pilates", "CrossFit"};
        reservas = new int[]{0, 0, 0, 0};

        setLayout(new BorderLayout());
        add(lblTitulo, BorderLayout.NORTH);

    }

    public void actualizarGrafica(int[] nuevasReservas) {
        reservas = nuevasReservas;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2D = (Graphics2D) g;

        int margen = 60;


        Color[] colores = {
        	    Color.BLUE,
        	    Color.RED,
        	    Color.GREEN,
        	    Color.ORANGE
        	};

        	for (int i = 0; i < actividades.length; i++) {

        	    int anchoBarra = reservas[i] * 20;

        	    g2D.setColor(colores[i]);
        	    g2D.fillRect(150, margen, anchoBarra, 30);

        	    g2D.setColor(Color.BLACK);

        	    g2D.drawString(actividades[i], 40, margen + 20);
        	    g2D.drawString(String.valueOf(reservas[i]), 160 + anchoBarra, margen + 20);

        	    margen += 60;
        	}
    }
}