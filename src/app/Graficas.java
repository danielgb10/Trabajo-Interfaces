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

    private String[] actividades;
    private int[] reservas;

    public Graficas() {

        setLayout(new BorderLayout());
        setBackground(Color.LIGHT_GRAY);

        lblTitulo = new JLabel("GRÁFICAS");
        lblTitulo.setHorizontalAlignment(JLabel.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 22));
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(15, 0, 10, 0));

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

        actividades = new String[] {
                "Yoga",
                "Spinning",
                "Pilates",
                "CrossFit"
        };

        reservas = new int[] {
                10, 15, 7, 20
        };

        cmbEligeGrafica.addActionListener(e -> repaint());
    }
    public void actualizarGrafica(int[] nuevasReservas) {
        reservas = nuevasReservas;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2D = (Graphics2D) g;

        String opcion = (String) cmbEligeGrafica.getSelectedItem();

        if (opcion.equals("Gráfico de barras horizontales")) {

            int margen = 140;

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
                g2D.setFont(new Font("Arial", Font.BOLD, 14));
                
                g2D.drawString(actividades[i], 40, margen + 20);
                g2D.drawString(String.valueOf(reservas[i]),
                        160 + anchoBarra,
                        margen + 20);

                margen += 60;
            }

        } else {

            int xInicial = 100;
            int yBase = 420;
            int separacion = 120;

            g2D.setColor(Color.BLUE);

            for (int i = 0; i < reservas.length - 1; i++) {

                int x1 = xInicial + (i * separacion);
                int y1 = yBase - reservas[i] * 10;

                int x2 = xInicial + ((i + 1) * separacion);
                int y2 = yBase - reservas[i + 1] * 10;

                g2D.drawLine(x1, y1, x2, y2);

                g2D.fillOval(x1 - 5, y1 - 5, 10, 10);

                g2D.drawString(
                        actividades[i],
                        x1 - 20,
                        yBase + 20);
            }

            int ultimoX = xInicial + ((reservas.length - 1) * separacion);
            int ultimoY = yBase - reservas[reservas.length - 1] * 10;

            g2D.fillOval(ultimoX - 5, ultimoY - 5, 10, 10);

            g2D.drawString(
                    actividades[actividades.length - 1],
                    ultimoX - 20,
                    yBase + 20);
        }
    }
}