package simulacion.controlador;

import java.util.Arrays;
import simulacion.modelo.MonteCarlo;
import simulacion.modelo.Resultado;
import simulacion.vista.VistaConsola;

public class ControladorSimulacion {
    private static final int[] TAMANOS = {1_000, 10_000, 100_000, 1_000_000};
    private static final long SEMILLA = 12_345L;
    private static final int REPETICIONES = 5;
    private static final int CALENTAMIENTOS = 3;

    public void ejecutar() {
        MonteCarlo monteCarlo = new MonteCarlo();
        VistaConsola vista = new VistaConsola();

        for (int i = 0; i < CALENTAMIENTOS; i++) {
            monteCarlo.simular(100_000, SEMILLA);
        }

        vista.mostrarEncabezado();
        for (int n : TAMANOS) {
            long[] tiemposNs = new long[REPETICIONES];
            // Cada medición reinicia el generador con la misma semilla.
            Resultado resultado = null;
            for (int i = 0; i < REPETICIONES; i++) {
                long inicio = System.nanoTime();
                resultado = monteCarlo.simular(n, SEMILLA);
                tiemposNs[i] = System.nanoTime() - inicio;
            }

            Arrays.sort(tiemposNs);
            double medianaMs = tiemposNs[REPETICIONES / 2] / 1_000_000.0;
            vista.mostrarResultado(resultado, medianaMs);
        }
    }
}
