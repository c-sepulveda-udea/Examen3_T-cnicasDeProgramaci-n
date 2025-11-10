import models.RegistroTemperatura;
import services.ProcesadorTemperaturas;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        ProcesadorTemperaturas procesador = new ProcesadorTemperaturas();

        String ruta = "data/temperaturas.csv";
        List<RegistroTemperatura> registros = procesador.cargarDatos(ruta);

        System.out.println("Datos cargados desde el archivo CSV:");
        registros.forEach(System.out::println);

        // Mostrar la gráfica de promedios
        procesador.mostrarGraficaPromedios(registros);
    }
}
