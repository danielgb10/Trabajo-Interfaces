package app;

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

		GestionSocios gestionSocios = new GestionSocios();
		ActividadesReservas actividadesReservas = new ActividadesReservas();
        
        pestanas.addTab("Gestión de Socios", gestionSocios);
        pestanas.addTab("Actividades y Reservas", actividadesReservas);
        pestanas.addTab("Gráficas", new JPanel());
        
        add(pestanas);
        

	}
	public static void main(String[] args) {
		Principal ventana = new Principal();
		ventana.setVisible(true);


	}

}
