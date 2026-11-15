package simulacion.modelo;

public class MonteCarlo {
    public Resultado simular(int n, long semilla) {
        GeneradorAleatorio generador = new GeneradorAleatorio(semilla);
        int dentro = 0;

        for (int i = 0; i < n; i++) {
            double x = generador.siguiente();
            double y = generador.siguiente();
            if (x * x + y * y <= 1.0) {
                dentro++;
            }
        }

        double piEstimado = 4.0 * dentro / n;
        return new Resultado(n, dentro, piEstimado, Math.abs(piEstimado - Math.PI));
    }
}
