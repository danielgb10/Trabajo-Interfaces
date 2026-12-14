package app;

import java.awt.Color;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;

public class Principal extends JFrame {

	public Principal() {
		setTitle("SPORTGIL");
        setSize(900, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        //pestañas
        JTabbedPane pestanas = new JTabbedPane();

        Graficas graficas = new Graficas();
        ActividadesReservas actividades = new ActividadesReservas(graficas);
        GestionSocios socios = new GestionSocios(actividades);
        Ocupacion ocupacion = new Ocupacion();
        
        pestanas.addTab("Gestión de socios", socios);
        pestanas.addTab("Actividades y reservas", actividades);
        pestanas.addTab("Gráficas", graficas);
        pestanas.addTab("Ocupación", ocupacion);
        
        add(pestanas);
	}
	public static void main(String[] args) {
		Principal ventana = new Principal();
		ventana.setVisible(true);


	}

}
