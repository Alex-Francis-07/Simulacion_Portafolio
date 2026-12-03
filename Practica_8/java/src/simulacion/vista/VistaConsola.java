package simulacion.vista;

import java.util.List;
import simulacion.modelo.ResultadoEstadistico;

public class VistaConsola {

    public void mostrarResultadosUniforme(double mediaExp, double varianzaExp, int totalDatos) {
        System.out.println("=================================================================");
        System.out.println("1. GENERACIÓN DE VARIABLES ALEATORIAS UNIFORMES U(0,1)");
        System.out.println("=================================================================");
        System.out.printf("Cantidad de datos generados : %d%n", totalDatos);
        System.out.printf("Media experimental          : %.6f (Teórica: 0.500000)%n", mediaExp);
        System.out.printf("Varianza experimental       : %.6f (Teórica: 0.083333)%n%n", varianzaExp);
    }

    public void mostrarPrimerosValores(double[] x, double lambda, int cantidad) {
        System.out.println("=================================================================");
        System.out.printf("2. TRANSFORMADA INVERSA - DISTRIBUCIÓN EXPONENCIAL (lambda = %.2f)%n", lambda);
        System.out.println("=================================================================");
        System.out.printf("Cantidad de datos generados : %d%n", x.length);
        System.out.printf("Primeros %d valores generados:%n", cantidad);
        int limite = Math.min(cantidad, x.length);
        for (int i = 0; i < limite; i++) {
            System.out.printf("  X[%d] = %.6f%n", i + 1, x[i]);
        }
        System.out.println();
    }

    public void mostrarComparacionEstadistica(ResultadoEstadistico res) {
        System.out.println("=================================================================");
        System.out.printf("4. COMPARACIÓN DE MEDIDAS ESTADÍSTICAS (lambda = %.2f)%n", res.getLambda());
        System.out.println("=================================================================");
        System.out.printf("Media experimental          : %.6f%n", res.getMediaExperimental());
        System.out.printf("Media teórica (1/λ)         : %.6f%n", res.getMediaTeorica());
        System.out.printf("Error porcentual media      : %.4f%%%n", res.getErrorMediaPct());
        System.out.println("-----------------------------------------------------------------");
        System.out.printf("Varianza experimental       : %.6f%n", res.getVarianzaExperimental());
        System.out.printf("Varianza teórica (1/λ²)     : %.6f%n", res.getVarianzaTeorica());
        System.out.printf("Error porcentual varianza   : %.4f%%%n%n", res.getErrorVarianzaPct());
    }

    public void mostrarTablaComparativa(List<ResultadoEstadistico> resultados) {
        System.out.println("==========================================================================================");
        System.out.println("6. TABLA COMPARATIVA DE RESULTADOS POR VALOR DE LAMBDA");
        System.out.println("==========================================================================================");
        System.out.printf("%-6s | %-13s | %-18s | %-14s | %-16s | %-21s | %-16s%n",
                "λ", "Media Teo.", "Media Exp.", "Error Media(%)", "Varianza Teo.", "Varianza Exp.", "Error Var.(%)");
        System.out.println("------------------------------------------------------------------------------------------");
        for (ResultadoEstadistico r : resultados) {
            System.out.printf("%-6.1f | %-13.4f | %-18.4f | %-14.4f | %-16.4f | %-21.4f | %-16.4f%n",
                    r.getLambda(),
                    r.getMediaTeorica(),
                    r.getMediaExperimental(),
                    r.getErrorMediaPct(),
                    r.getVarianzaTeorica(),
                    r.getVarianzaExperimental(),
                    r.getErrorVarianzaPct());
        }
        System.out.println();
    }
}