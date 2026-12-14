package app;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;

import javax.swing.BorderFactory;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class Graficas extends JPanel {

    private JLabel lblTitulo;
    private JComboBox<String> cmbEligeGrafica;

    //datos que se representan en las gráficas
    private String[] actividades;
    private int[] reservas;

    public Graficas() {

        setLayout(new BorderLayout());
        setBackground(Color.LIGHT_GRAY);

        lblTitulo = new JLabel("GRÁFICAS");
        lblTitulo.setHorizontalAlignment(JLabel.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 22));
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(15, 0, 10, 0));

        //permite seleccionar el tipo de gráfica a mostrar
        String[] tiposGrafica = {
            "Gráfico de líneas y puntos",
            "Gráfico de barras horizontales"
        };

        cmbEligeGrafica = new JComboBox<>(tiposGrafica);

        JPanel panelSuperior = new JPanel();
        panelSuperior.setLayout(new BorderLayout());
        panelSuperior.setBackground(Color.LIGHT_GRAY);

        JPanel panelCombo = new JPanel();
        panelCombo.setBackground(Color.LIGHT_GRAY);
        panelCombo.add(cmbEligeGrafica);

        panelSuperior.add(lblTitulo, BorderLayout.NORTH);
        panelSuperior.add(panelCombo, BorderLayout.SOUTH);

        add(panelSuperior, BorderLayout.NORTH);

        //actividades del gimnasio que se representan gráficamente
        actividades = new String[] {
                "Yoga",
                "Spinning",
                "Pilates",
                "CrossFit"
        };
        
        //datos iniciales de reservas para cada actividad
        reservas = new int[] {
                10, 15, 7, 20
        };
        
        //actualiza automáticamente la gráfica cuando cambia el tipo seleccionado
        cmbEligeGrafica.addActionListener(e -> repaint());
    }
    
    //recibe nuevos datos de reservas y actualiza la gráfica
    public void actualizarGrafica(int[] nuevasReservas) {
        reservas = nuevasReservas;
        repaint();
    }

    //dibuja la gráfica seleccionada utilizando Graphics2D
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2D = (Graphics2D) g;

        //obtiene el tipo de gráfica elegido por el usuario
        String opcion = (String) cmbEligeGrafica.getSelectedItem();

        // Dibuja un gráfico de barras horizontales
        if (opcion.equals("Gráfico de barras horizontales")) {

            int margen = 140;
         
            // Colores asignados a cada actividad
            Color[] colores = {
                    Color.BLUE,
                    Color.RED,
                    Color.GREEN,
                    Color.ORANGE
            };

            for (int i = 0; i < actividades.length; i++) {
            	
            	// Calcula el tamaño de cada barra en función de las reservas
                int anchoBarra = reservas[i] * 20;

                //dibuja la barra horizontal con el color asignado a la actividad
                g2D.setColor(colores[i]);
                g2D.fillRect(150, margen, anchoBarra, 30);

                g2D.setColor(Color.BLACK);
                g2D.setFont(new Font("Arial", Font.BOLD, 14));
                
                // Dibuja el nombre de la actividad y su número de reservas
                g2D.drawString(actividades[i], 40, margen + 20);
                
                //muestra el número de reservas al final de la barra
                g2D.drawString(String.valueOf(reservas[i]),
                        160 + anchoBarra,
                        margen + 20);
                
                //desplaza la siguiente barra hacia abajo
                margen += 60;
            }

         //dibuja un gráfico de líneas y puntos
        } else {
        	
        	//coordenadas base utilizadas para construir la gráfica
            int xInicial = 100;
            int yBase = 420;
            int separacion = 120;

            g2D.setColor(Color.BLUE);

            for (int i = 0; i < reservas.length - 1; i++) {
            	//calcula las coordenadas de los puntos que representan las reservas
                int x1 = xInicial + (i * separacion);
                int y1 = yBase - reservas[i] * 10;

                int x2 = xInicial + ((i + 1) * separacion);
                int y2 = yBase - reservas[i + 1] * 10;

                //une los puntos de reservas mediante líneas
                g2D.drawLine(x1, y1, x2, y2);

                //dibuja el punto correspondiente a la actividad
                g2D.fillOval(x1 - 5, y1 - 5, 10, 10);

                //muestra el nombre de la actividad en el eje horizontal
                g2D.drawString(actividades[i], x1 - 20, yBase + 20);
            }

            // Dibuja el último punto de la gráfica
            int ultimoX = xInicial + ((reservas.length - 1) * separacion);
            int ultimoY = yBase - reservas[reservas.length - 1] * 10;

            g2D.fillOval(ultimoX - 5, ultimoY - 5, 10, 10);

            g2D.drawString(actividades[actividades.length - 1],  ultimoX - 20, yBase + 20);
        }
    }
}