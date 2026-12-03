package simulacion.vista;
import java.nio.file.*;
import java.io.IOException;
import java.util.*;
import simulacion.modelo.AnalizadorEstadistico.Resultado;

public final class VistaConsola {
    public static void mostrar(List<Resultado> filas,Path ruta) throws IOException {
        List<String> csv=new ArrayList<>();
        csv.add("k,propuesta,N,M,aceptados,rechazados,eficiencia,teorica,media,media_teorica,varianza,varianza_teorica,ks_D");
        System.out.println("k  Propuesta     N       A       R      E (%)    Teórica (%)");
        for(var f:filas){System.out.printf(Locale.ROOT,"%d  %-10s %6d %7d %7d %9.2f %12.2f%n",f.k(),f.propuesta(),f.n(),f.a(),f.r(),f.e(),f.et());csv.add(f.csv());}
        Files.write(ruta.resolve("resumen.csv"),csv);
    }
}
