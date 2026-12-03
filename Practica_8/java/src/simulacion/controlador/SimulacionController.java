package simulacion.controlador;

import java.util.ArrayList;
import java.util.List;
import simulacion.modelo.AnalizadorEstadistico;
import simulacion.modelo.GeneradorVariables;
import simulacion.modelo.ResultadoEstadistico;
import simulacion.vista.VistaConsola;
import simulacion.vista.VistaGrafica;

public class SimulacionController {
    private final GeneradorVariables generador;
    private final AnalizadorEstadistico analizador;
    private final VistaConsola vistaConsola;
    private final VistaGrafica vistaGrafica;

    public SimulacionController() {
        this.generador = new GeneradorVariables();
        this.analizador = new AnalizadorEstadistico();
        this.vistaConsola = new VistaConsola();
        this.vistaGrafica = new VistaGrafica();
    }

    public void ejecutarPractica() {
        // 1. Generación de variables aleatorias uniformes (N = 10000)
        int n = 10000;
        double[] u = generador.generarUniformes(n);
        double mediaU = analizador.calcularMedia(u);
        double varianzaU = analizador.calcularVarianza(u);
        vistaConsola.mostrarResultadosUniforme(mediaU, varianzaU, n);
        vistaGrafica.graficarHistogramaUniforme(u);

        // 2. Aplicación de la Transformada Inversa (lambda = 0.5)
        double lambdaBase = 0.5;
        double[] xBase = generador.aplicarTransformadaInversa(u, lambdaBase);
        vistaConsola.mostrarPrimerosValores(xBase, lambdaBase, 10);

        // 3. Construcción del histograma y comparación teórica
        int puntos = 300;
        double[] xTeorico = new double[puntos];
        for (int i = 0; i < puntos; i++) {
            xTeorico[i] = (12.0 * i) / (puntos - 1);
        }
        double[] yTeorico = analizador.calcularDensidadTeorica(xTeorico, lambdaBase);
        vistaGrafica.graficarExponencialVsTeorica(xBase, xTeorico, yTeorico, lambdaBase);

        // 4. Comparación de medidas estadísticas para lambda = 0.5
        ResultadoEstadistico resBase = analizador.compararEstadisticas(xBase, lambdaBase);
        vistaConsola.mostrarComparacionEstadistica(resBase);

        // 5. Experimentación con diferentes valores de lambda = [0.5, 1.0, 2.0]
        double[] tasas = {0.5, 1.0, 2.0};
        List<double[]> muestrasX = new ArrayList<>();
        List<ResultadoEstadistico> resultadosTabla = new ArrayList<>();

        for (double lambda : tasas) {
            double[] xActual = generador.aplicarTransformadaInversa(u, lambda);
            muestrasX.add(xActual);
            resultadosTabla.add(analizador.compararEstadisticas(xActual, lambda));
        }

        vistaConsola.mostrarTablaComparativa(resultadosTabla);
        vistaGrafica.graficarComparacionLambdas(tasas, muestrasX);
    }
}