package app;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.Timer;

public class Ocupacion extends JPanel {
	
	public JLabel lblTitulo;
    private JComboBox<String> cmbActividad;
    private JButton btnMostrar;

    public int porcentajeActual = 0;
    public int porcentajeObjetivo = 0;
    
	public Timer timer;

	public Ocupacion() {
		setLayout(new BorderLayout());

        JLabel titulo = new JLabel("CONTROL DE OCUPACIÓN");
        titulo.setHorizontalAlignment(SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 24));

        add(titulo, BorderLayout.NORTH);

        JPanel superior = new JPanel();

        cmbActividad = new JComboBox<>();
        cmbActividad.addItem("Yoga");
        cmbActividad.addItem("Spinning");
        cmbActividad.addItem("Pilates");
        cmbActividad.addItem("CrossFit");

        btnMostrar = new JButton("Mostrar ocupación");

        superior.add(new JLabel("Actividad:"));
        superior.add(cmbActividad);
        superior.add(btnMostrar);

        add(superior, BorderLayout.SOUTH);

        timer = new Timer(20, new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				if(porcentajeActual < porcentajeObjetivo) {
					porcentajeActual ++;
					repaint();
				} else {
					timer.stop();
				}
				
			}
		});
	  
	    
	    btnMostrar.addActionListener(e -> cargarPorcentaje());
	    
        add(superior, BorderLayout.SOUTH);
	}
	
	private void cargarPorcentaje() {
		String actividad = (String) cmbActividad.getSelectedItem();
		
		switch (actividad) {
		case "Yoga":
			porcentajeObjetivo = 30;
			break;
		case "Spinning":
			porcentajeObjetivo = 65;
			break;
		case "Pilates":
			porcentajeObjetivo = 85;
			break;
		case "CrossFit":
			porcentajeObjetivo = 100;
			break;
		}
		porcentajeActual = 0;
		timer.start();
	}
	
	@Override
    protected void paintComponent(Graphics g) {
    	super.paintComponent(g);
    	
    	Graphics2D g2d = (Graphics2D) g;
    	
    	int anchoBarra = 120;
    	int altoBarra = 300;
    	
    	int x = getWidth() / 2 - anchoBarra /2;
    	int y = 120;
    	
    	g2d.setColor(Color.LIGHT_GRAY);
    	g2d.fillRect(x, y, anchoBarra, altoBarra);

    	Color color;
    	
    	if(porcentajeActual < 50) {
    		color = Color.GREEN; 
    	} else if(porcentajeActual < 80) {
    		color = Color.YELLOW;
    	} else {
    		color = Color.RED;
    	}
    	
    	int altura = (int) (altoBarra * porcentajeActual / 100.0);
    	
    	g2d.setColor(color);
    	g2d.fillRect(x, y + altoBarra - altura, anchoBarra, altura);
    	
    	g2d.setColor(Color.BLACK);
    	g2d.drawRect(x, y, anchoBarra, altoBarra);
    	
    	g2d.setFont(new Font("Arial", Font.BOLD, 20));
    	g2d.drawString(porcentajeActual + "%", x + 30, y -20);
    }
    
}
