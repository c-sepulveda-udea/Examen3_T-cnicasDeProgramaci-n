package services;

import javax.swing.*;
import java.awt.*;
import java.util.Map;

public class GraficaTemperaturas extends JPanel {

    private Map<String, Double> promedios;

    public GraficaTemperaturas(Map<String, Double> promedios) {
        this.promedios = promedios;
    }
    
    // Dibuja las barras de la gráfica
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        int x = 60;
        int maxAltura = 250;
        int anchoBarra = 80;
        double maxTemp = promedios.values().stream().max(Double::compare).orElse(1.0);

        for (Map.Entry<String, Double> entry : promedios.entrySet()) {
            int altura = (int) ((entry.getValue() / maxTemp) * maxAltura);
            g.setColor(Color.BLUE);
            g.fillRect(x, getHeight() - altura - 60, anchoBarra, altura);
            g.setColor(Color.BLACK);
            g.drawRect(x, getHeight() - altura - 60, anchoBarra, altura);
            g.drawString(entry.getKey(), x + 10, getHeight() - 30);
            g.drawString(String.format("%.1f°C", entry.getValue()), x + 10, getHeight() - altura - 70);
            x += 120;
        }
    }

    // Método con texto debajo de la gráfica
    public static void mostrarConTexto(Map<String, Double> promedios, String textoHTML) {
        JFrame frame = new JFrame("Promedio de Temperaturas por Ciudad");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        // Panel de barras
        frame.add(new GraficaTemperaturas(promedios), BorderLayout.CENTER);

        // Etiqueta con texto informativo
        JLabel etiqueta = new JLabel(textoHTML, SwingConstants.CENTER);
        etiqueta.setFont(new Font("Arial", Font.BOLD, 14));
        etiqueta.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        frame.add(etiqueta, BorderLayout.SOUTH);

        frame.setSize(700, 480);
        frame.setVisible(true);
    }
}
