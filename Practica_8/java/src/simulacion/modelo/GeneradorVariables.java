package simulacion.modelo;

import java.util.Random;

public class GeneradorVariables {
    private final Random random;

    public GeneradorVariables() {
        this.random = new Random();
    }

    /**
     * ALGORITMO Generar_Uniformes:
     * Crea vector U de tamaño N en el intervalo abierto (0, 1).
     */
    public double[] generarUniformes(int n) {
        if (n <= 0) {
            throw new IllegalArgumentException("El tamaño de muestra N debe ser mayor que cero.");
        }
        double[] u = new double[n];
        for (int i = 0; i < n; i++) {
            double valor = random.nextDouble();
            while (valor <= 0.0 || valor >= 1.0) {
                valor = random.nextDouble();
            }
            u[i] = valor;
        }
        return u;
    }

    /**
     * ALGORITMO Transformada_Inversa:
     * Verifica lambda > 0 y calcula X = -ln(1 - U) / lambda.
     */
    public double[] aplicarTransformadaInversa(double[] u, double lambda) {
        if (lambda <= 0.0) {
            throw new IllegalArgumentException("El parámetro lambda debe ser mayor que cero.");
        }
        double[] x = new double[u.length];
        for (int i = 0; i < u.length; i++) {
            x[i] = -Math.log(1.0 - u[i]) / lambda;
        }
        return x;
    }
}