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

    //variables que controlan la animación de la barra
    public int porcentajeActual = 0;
    public int porcentajeObjetivo = 0;
    
    //timer utilizado para animar el llenado de la barra
	public Timer timer;

	public Ocupacion() {
		setLayout(new BorderLayout());

        JLabel titulo = new JLabel("CONTROL DE OCUPACIÓN");
        titulo.setHorizontalAlignment(SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 24));

        add(titulo, BorderLayout.NORTH);

        JPanel superior = new JPanel();
        
        //desplegable con las actividades disponibles
        cmbActividad = new JComboBox<>();
        cmbActividad.addItem("Yoga");
        cmbActividad.addItem("Spinning");
        cmbActividad.addItem("Pilates");
        cmbActividad.addItem("CrossFit");

        //botón que inicia el cálculo y la animación de la ocupación
        btnMostrar = new JButton("Mostrar ocupación");

        superior.add(new JLabel("Actividad:"));
        superior.add(cmbActividad);
        superior.add(btnMostrar);

        add(superior, BorderLayout.SOUTH);

        //timer que incrementa progresivamente el porcentaje mostrado
        timer = new Timer(20, new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				//va aumentando la barra hasta llegar al porcentaje objetivo
				if(porcentajeActual < porcentajeObjetivo) {
					porcentajeActual ++;
					//redibuja la barra cada vez que cambia su tamaño
					repaint();
				} else {
					//detiene la animación cuando se alcanza el porcentaje final
					timer.stop();
				}
				
			}
		});
	  
        //ejecuta el cálculo de ocupación al pulsar el botón
	    btnMostrar.addActionListener(e -> cargarPorcentaje());
	    
        add(superior, BorderLayout.SOUTH);
	}
	
	//método que asigna un porcentaje de ocupación a cada actividad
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
		//reinicia la barra para comenzar la animación desde cero
		porcentajeActual = 0;
		timer.start();
	}
	
	//dibuja la barra de ocupación con Graphics2D
	@Override
    protected void paintComponent(Graphics g) {
    	super.paintComponent(g);
    	
    	Graphics2D g2d = (Graphics2D) g;
    	
    	//tamaño de la barra vertical
    	int anchoBarra = 120;
    	int altoBarra = 300;
    	
    	//calcula la posición horizontal para centrar la barra en la ventana
    	int x = getWidth() / 2 - anchoBarra /2;
    	int y = 120;
    	
    	g2d.setColor(Color.LIGHT_GRAY);
    	g2d.fillRect(x, y, anchoBarra, altoBarra);

    	Color color;
    	
    	//cambia el color según el nivel de ocupación
    	if(porcentajeActual < 50) {
    		color = Color.GREEN; 
    	} else if(porcentajeActual < 80) {
    		color = Color.YELLOW;
    	} else {
    		color = Color.RED;
    	}
    	
    	//calcula la altura que debe ocupar la barra según el porcentaje
    	int altura = (int) (altoBarra * porcentajeActual / 100.0);
    	
    	g2d.setColor(color);
    	
    	//rellena la barra desde abajo hacia arriba
    	g2d.fillRect(x, y + altoBarra - altura, anchoBarra, altura);
    	
    	g2d.setColor(Color.BLACK);
    	
    	//dibuja el borde exterior de la barra
    	g2d.drawRect(x, y, anchoBarra, altoBarra);
    	
    	g2d.setFont(new Font("Arial", Font.BOLD, 20));
    	
    	//muestra el porcentaje actual encima de la barra
    	g2d.drawString(porcentajeActual + "%", x + 30, y -20);
    }
    
}
