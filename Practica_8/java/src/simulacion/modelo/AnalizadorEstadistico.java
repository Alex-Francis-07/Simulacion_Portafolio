package simulacion.modelo;

public class AnalizadorEstadistico {

    public double calcularMedia(double[] datos) {
        double suma = 0.0;
        for (double v : datos) {
            suma += v;
        }
        return suma / datos.length;
    }

    public double calcularVarianza(double[] datos) {
        double media = calcularMedia(datos);
        double sumaCuadrados = 0.0;
        for (double v : datos) {
            double diff = v - media;
            sumaCuadrados += diff * diff;
        }
        return sumaCuadrados / (datos.length - 1);
    }

    /**
     * ALGORITMO Comparar_Distribuciones (densidad teórica):
     * Calcula f(x) = lambda * exp(-lambda * x) para cada punto x.
     */
    public double[] calcularDensidadTeorica(double[] xVals, double lambda) {
        if (lambda <= 0.0) {
            throw new IllegalArgumentException("El parámetro lambda debe ser mayor que cero.");
        }
        double[] densidad = new double[xVals.length];
        for (int i = 0; i < xVals.length; i++) {
            densidad[i] = lambda * Math.exp(-lambda * xVals[i]);
        }
        return densidad;
    }

    /**
     * ALGORITMO Comparar_Estadisticas:
     * Calcula medidas experimentales, teóricas y errores porcentuales.
     */
    public ResultadoEstadistico compararEstadisticas(double[] muestra, double lambda) {
        if (lambda <= 0.0) {
            throw new IllegalArgumentException("El parámetro lambda debe ser mayor que cero.");
        }

        double mediaExp = calcularMedia(muestra);
        double varianzaExp = calcularVarianza(muestra);

        double mediaTeo = 1.0 / lambda;
        double varianzaTeo = 1.0 / (lambda * lambda);

        double errorMedia = Math.abs(mediaExp - mediaTeo) / mediaTeo * 100.0;
        double errorVarianza = Math.abs(varianzaExp - varianzaTeo) / varianzaTeo * 100.0;

        return new ResultadoEstadistico(
                lambda,
                mediaTeo,
                mediaExp,
                errorMedia,
                varianzaTeo,
                varianzaExp,
                errorVarianza
        );
    }
}