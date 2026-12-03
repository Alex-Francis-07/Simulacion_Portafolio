package simulacion.modelo;

public class ResultadoEstadistico {
    private final double lambda;
    private final double mediaTeorica;
    private final double mediaExperimental;
    private final double errorMediaPct;
    private final double varianzaTeorica;
    private final double varianzaExperimental;
    private final double errorVarianzaPct;

    public ResultadoEstadistico(
            double lambda,
            double mediaTeorica,
            double mediaExperimental,
            double errorMediaPct,
            double varianzaTeorica,
            double varianzaExperimental,
            double errorVarianzaPct) {
        this.lambda = lambda;
        this.mediaTeorica = mediaTeorica;
        this.mediaExperimental = mediaExperimental;
        this.errorMediaPct = errorMediaPct;
        this.varianzaTeorica = varianzaTeorica;
        this.varianzaExperimental = varianzaExperimental;
        this.errorVarianzaPct = errorVarianzaPct;
    }

    public double getLambda() {
        return lambda;
    }

    public double getMediaTeorica() {
        return mediaTeorica;
    }

    public double getMediaExperimental() {
        return mediaExperimental;
    }

    public double getErrorMediaPct() {
        return errorMediaPct;
    }

    public double getVarianzaTeorica() {
        return varianzaTeorica;
    }

    public double getVarianzaExperimental() {
        return varianzaExperimental;
    }

    public double getErrorVarianzaPct() {
        return errorVarianzaPct;
    }
}