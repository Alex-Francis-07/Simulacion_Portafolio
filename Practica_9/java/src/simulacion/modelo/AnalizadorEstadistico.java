package simulacion.modelo;
import java.util.Arrays;
import java.util.Locale;
import simulacion.modelo.GeneradorVariables.Muestra;

public final class AnalizadorEstadistico {
    public record Resultado(int k,String propuesta,int n,double m,int a,int r,double e,double et,double media,double mt,double varianza,double vt,double ks) {
        public String csv(){return String.format(Locale.ROOT,"%d,%s,%d,%.12f,%d,%d,%.10f,%.10f,%.10f,%.10f,%.10f,%.10f,%.10f",k,propuesta,n,m,a,r,e,et,media,mt,varianza,vt,ks);}
    }
    public static Resultado analizar(Muestra m){
        int n=m.x().length, k=m.k(), a=0; double suma=0;
        double[] datos=new double[n];
        for(int i=0;i<n;i++) if(m.aceptados()[i]) {datos[a++]=m.x()[i]; suma+=m.x()[i];}
        double media=a==0?Double.NaN:suma/a, var=0, d=0;
        for(int i=0;i<a;i++) var+=Math.pow(datos[i]-media,2);
        Arrays.sort(datos,0,a);
        for(int i=0;i<a;i++){double c=Math.pow(datos[i],k);d=Math.max(d,Math.max((i+1.0)/a-c,c-(double)i/a));}
        return new Resultado(k,m.propuesta(),n,m.m(),a,n-a,100.0*a/n,100/m.m(),media,k/(k+1.0),a==0?Double.NaN:var/a,k/(Math.pow(k+1,2)*(k+2)),a==0?Double.NaN:d);
    }
}
