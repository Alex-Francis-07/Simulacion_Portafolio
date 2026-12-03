package simulacion.modelo;
import java.util.Random;

public final class GeneradorVariables {
    public record Muestra(int k, String propuesta, double m, double[] x, double[] u, boolean[] aceptados) {
        public double f(double v) { return k*Math.pow(v,k-1); }
        public double g(double v) { return propuesta.equals("uniforme") ? 1 : .5+.5*f(v); }
        public double umbral(double v) { return f(v)/(m*g(v)); }
    }
    public static Muestra generar(int n, int k, String propuesta, Random rng) {
        if(n<=0 || (k!=2 && k!=3) || (!propuesta.equals("uniforme") && !propuesta.equals("mezcla")))
            throw new IllegalArgumentException("Parámetros inválidos");
        boolean mezcla=propuesta.equals("mezcla");
        double m=mezcla ? 2.0*k/(k+1):k;
        double[] x=new double[n], u=new double[n]; boolean[] a=new boolean[n];
        Muestra muestra=new Muestra(k,propuesta,m,x,u,a);
        for(int i=0;i<n;i++) {
            x[i]=rng.nextDouble();
            if(mezcla && rng.nextDouble()<.5) x[i]=Math.pow(x[i],1.0/k);
            u[i]=rng.nextDouble(); a[i]=u[i]<=muestra.umbral(x[i]);
        }
        return muestra;
    }
}
