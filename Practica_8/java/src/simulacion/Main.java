package simulacion;

import javax.swing.SwingUtilities;
import simulacion.controlador.SimulacionController;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            SimulacionController controlador = new SimulacionController();
            controlador.ejecutarPractica();
        });
    }
}