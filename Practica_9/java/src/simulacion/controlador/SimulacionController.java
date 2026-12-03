package simulacion.controlador;
import java.nio.file.*;
import java.io.IOException;
import java.util.*;
import simulacion.modelo.GeneradorVariables;
import simulacion.modelo.AnalizadorEstadistico;
import simulacion.vista.*;

public final class SimulacionController {
    public static void ejecutar(Path ruta,long semilla,boolean mostrar) throws IOException {
        Files.createDirectories(ruta);Random rng=new Random(semilla);
        var filas=new ArrayList<AnalizadorEstadistico.Resultado>();
        for(int k:new int[]{2,3}){
            for(int n:new int[]{1000,5000,10000}){var m=GeneradorVariables.generar(n,k,"uniforme",rng);filas.add(AnalizadorEstadistico.analizar(m));VistaGrafica.graficar(m,ruta,mostrar);}
            var m=GeneradorVariables.generar(10000,k,"mezcla",rng);filas.add(AnalizadorEstadistico.analizar(m));VistaGrafica.graficar(m,ruta,mostrar);
        }
        VistaConsola.mostrar(filas,ruta);
    }
}
