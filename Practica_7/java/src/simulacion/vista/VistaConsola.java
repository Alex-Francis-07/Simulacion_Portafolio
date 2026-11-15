package simulacion.vista;

import java.util.Locale;
import simulacion.modelo.Resultado;

public class VistaConsola {
    public void mostrarEncabezado() {
        System.out.println("n,puntos_dentro,pi_estimado,error_absoluto,tiempo_ms");
    }

    public void mostrarResultado(Resultado resultado, double tiempoMs) {
        System.out.printf(
            Locale.ROOT, "%d,%d,%.10f,%.10f,%.6f%n",
            resultado.n(), resultado.dentro(), resultado.piEstimado(),
            resultado.errorAbsoluto(), tiempoMs
        );
    }
}
