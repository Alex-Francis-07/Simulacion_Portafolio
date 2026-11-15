package simulacion.modelo;

/** Generador congruencial lineal de 32 bits compartido con Python. */
public class GeneradorAleatorio {
    private static final long MODULO = 1L << 32;
    private static final long MULTIPLICADOR = 1_664_525L;
    private static final long INCREMENTO = 1_013_904_223L;

    private long estado;

    public GeneradorAleatorio(long semilla) {
        estado = Math.floorMod(semilla, MODULO);
    }

    public double siguiente() {
        estado = (MULTIPLICADOR * estado + INCREMENTO) % MODULO;
        return (double) estado / MODULO;
    }
}
