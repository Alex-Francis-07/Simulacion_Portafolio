package simulacion;
import java.nio.file.Path;
import simulacion.controlador.SimulacionController;

public class Main {
    public static void main(String[] args) throws Exception {
        long semilla=2026;boolean mostrar=false;
        for(int i=0;i<args.length;i++){
            if(args[i].equals("--mostrar"))mostrar=true;
            else if(args[i].equals("--semilla") && i+1<args.length)semilla=Long.parseLong(args[++i]);
            else throw new IllegalArgumentException("Uso: simulacion.Main [--semilla N] [--mostrar]");
        }
        SimulacionController.ejecutar(Path.of("resultados","java"),semilla,mostrar);
    }
}
