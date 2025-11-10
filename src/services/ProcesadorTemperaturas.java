package services;

import models.RegistroTemperatura;
import java.util.*;
import java.util.stream.*;
import java.nio.file.*;
import java.io.IOException;

public class ProcesadorTemperaturas {

    public List<RegistroTemperatura> cargarDatos(String rutaArchivo) {
        try {
            return Files.lines(Paths.get(rutaArchivo))
                    .skip(1)
                    .map(linea -> linea.split(","))
                    .map(partes -> new RegistroTemperatura(
                            partes[0],
                            partes[1],
                            Double.parseDouble(partes[2])
                    ))
                    .collect(Collectors.toList());
        } catch (IOException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
            return Collections.emptyList();
        }
    }

    // Mostrar gráfica y los extremos de los promedios
    public void mostrarGraficaPromedios(List<RegistroTemperatura> registros) {
        Map<String, Double> promedios = registros.stream()
                .collect(Collectors.groupingBy(
                        RegistroTemperatura::getCiudad,
                        Collectors.averagingDouble(RegistroTemperatura::getTemperatura)
                ));

        // Encontrar la ciudad más calurosa y más fría por promedio
        Map.Entry<String, Double> max = promedios.entrySet().stream()
                .max(Map.Entry.comparingByValue()).get();

        Map.Entry<String, Double> min = promedios.entrySet().stream()
                .min(Map.Entry.comparingByValue()).get();

        // Mostrar en consola
        System.out.println("\nSegún los promedios:");
        System.out.println("Ciudad más calurosa: " + max.getKey() + " con " + String.format("%.1f°C", max.getValue()));
        System.out.println("Ciudad más fría: " + min.getKey() + " con " + String.format("%.1f°C", min.getValue()));

        // Crear texto visual con colores
        String resumenHTML = "<html><b>Según los promedios:</b><br>" +
                "<span style='color:red;'>Ciudad más calurosa: " + max.getKey() +
                " (" + String.format("%.1f°C", max.getValue()) + ")</span><br>" +
                "<span style='color:blue;'>Ciudad más fría: " + min.getKey() +
                " (" + String.format("%.1f°C", min.getValue()) + ")</span></html>";

        GraficaTemperaturas.mostrarConTexto(promedios, resumenHTML);
    }

    // Analiza las temperaturas para una fecha específica y muestra la ciudad más calurosa y la más fría
    public void mostrarExtremosPorFecha(List<RegistroTemperatura> registros, String fecha) {
        List<RegistroTemperatura> filtrados = registros.stream()
                .filter(r -> r.getFecha().equals(fecha))
                .toList();

        if (filtrados.isEmpty()) {
            System.out.println("No hay datos para la fecha " + fecha);
            return;
        }

        RegistroTemperatura max = filtrados.stream()
                .max(Comparator.comparingDouble(RegistroTemperatura::getTemperatura))
                .get();

        RegistroTemperatura min = filtrados.stream()
                .min(Comparator.comparingDouble(RegistroTemperatura::getTemperatura))
                .get();

        System.out.println("\nPara la fecha " + fecha + ":");
        System.out.println("Ciudad más calurosa: " + max.getCiudad() + " con " + max.getTemperatura() + "°C");
        System.out.println("Ciudad más fría: " + min.getCiudad() + " con " + min.getTemperatura() + "°C");
    }
}
