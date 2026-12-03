package simulacion.vista;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.Path2D;
import java.awt.geom.Rectangle2D;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import javax.swing.JFrame;
import javax.swing.JPanel;

/** Visualizaciones de los algoritmos 1, 3 y 5, sin dependencias externas. */
public class VistaGrafica {
    private static final Color AZUL = new Color(31, 119, 180);
    private static final Color VERDE = new Color(25, 128, 103);
    private static final Color NARANJA = new Color(217, 103, 20);
    private static final Color ROJO = new Color(185, 42, 55);
    private static final Color TEXTO = new Color(32, 46, 62);
    private static final Color REJILLA = new Color(224, 230, 237);

    public void graficarHistogramaUniforme(double[] u) {
        Serie serie = new Serie("Muestra U(0,1)", AZUL, u, 1.0, 20,
                new double[]{0, 1}, new double[]{1, 1});
        abrir("Algoritmo 1: Histograma uniforme", new PanelGrafica(
                "Distribución uniforme U(0,1)",
                "Algoritmo 1  |  N = " + u.length + "  |  f(u) = 1",
                "Valor de u", 1, 5, List.of(serie), false), 60, 60);
    }

    public void graficarExponencialVsTeorica(double[] x, double[] xTeorico,
            double[] yTeorico, double lambda) {
        Serie serie = new Serie("Muestra exponencial", VERDE, x, 12, 35,
                xTeorico, yTeorico);
        abrir("Algoritmo 3: Exponencial empírica y teórica", new PanelGrafica(
                "Distribución exponencial: empírica vs. teórica",
                "Algoritmo 3  |  N = " + x.length + "  |  λ = " + lambda
                        + "  |  f(x) = λe^(−λx)",
                "Valor de x", 12, 6, List.of(serie), false), 100, 100);
    }

    public void graficarComparacionLambdas(double[] tasas, List<double[]> muestrasX) {
        double maxX = 8;
        Color[] colores = {AZUL, NARANJA, VERDE};
        List<Serie> series = new ArrayList<>();
        for (int t = 0; t < tasas.length; t++) {
            double lambda = tasas[t];
            double[] x = new double[301];
            double[] y = new double[x.length];
            for (int i = 0; i < x.length; i++) {
                x[i] = maxX * i / (x.length - 1);
                y[i] = lambda * Math.exp(-lambda * x[i]);
            }
            series.add(new Serie("λ = " + lambda, colores[t % colores.length],
                    muestrasX.get(t), maxX, 32, x, y));
        }
        abrir("Algoritmo 5: Comparación de tasas", new PanelGrafica(
                "Comparación de distribuciones exponenciales",
                "Algoritmo 5  |  N = " + muestrasX.get(0).length + " por tasa  |  Barras: muestra · líneas: teoría",
                "Valor de x", maxX, 8, series, true), 140, 140);
    }

    private void abrir(String titulo, JPanel panel, int x, int y) {
        JFrame frame = new JFrame(titulo);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.add(panel);
        frame.pack();
        frame.setMinimumSize(new Dimension(720, 480));
        frame.setLocation(x, y);
        frame.setVisible(true);
    }

    /** Densidad por intervalo: frecuencia / (N * ancho). */
    private static class Serie {
        final String nombre;
        final Color color;
        final double[] densidades, curvaX, curvaY;
        final int total, visibles;

        Serie(String nombre, Color color, double[] muestra, double maxX, int bins,
                double[] curvaX, double[] curvaY) {
            this.nombre = nombre;
            this.color = color;
            this.curvaX = curvaX;
            this.curvaY = curvaY;
            total = muestra.length;
            densidades = new double[bins];
            double ancho = maxX / bins;
            int dentro = 0;
            for (double v : muestra) {
                if (v >= 0 && v <= maxX) {
                    int idx = Math.min((int) (v / ancho), bins - 1);
                    densidades[idx]++;
                    dentro++;
                }
            }
            visibles = dentro;
            for (int i = 0; i < bins; i++) {
                densidades[i] /= total * ancho;
            }
        }
    }

    /** Panel común: escalas numéricas, cuadrícula, histogramas, curvas y leyenda. */
    private static class PanelGrafica extends JPanel {
        final String titulo, subtitulo, etiquetaX;
        final double maxX, maxY, pasoY;
        final int divisionesX, divisionesY;
        final List<Serie> series;
        final boolean comparativa;

        PanelGrafica(String titulo, String subtitulo, String etiquetaX,
                double maxX, int divisionesX, List<Serie> series, boolean comparativa) {
            this.titulo = titulo;
            this.subtitulo = subtitulo;
            this.etiquetaX = etiquetaX;
            this.maxX = maxX;
            this.divisionesX = divisionesX;
            this.series = series;
            this.comparativa = comparativa;
            double pico = 0;
            for (Serie s : series) {
                for (double d : s.densidades) pico = Math.max(pico, d);
                for (double d : s.curvaY) pico = Math.max(pico, d);
            }
            pasoY = pasoAgradable(pico * 1.12 / 6);
            divisionesY = Math.max(1, (int) Math.ceil(pico * 1.12 / pasoY - 1e-10));
            maxY = divisionesY * pasoY;
            setBackground(Color.WHITE);
            setPreferredSize(new Dimension(960, 590));
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            try {
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
                int izq = 88, der = 32, sup = 112, inf = 92;
                int w = getWidth() - izq - der;
                int h = getHeight() - sup - inf;
                if (w <= 0 || h <= 0) return;
                int base = sup + h;

                g2.setColor(TEXTO);
                g2.setFont(new Font("SansSerif", Font.BOLD, 21));
                g2.drawString(titulo, izq, 32);
                g2.setFont(new Font("SansSerif", Font.PLAIN, 13));
                g2.drawString(subtitulo, izq, 55);
                dibujarLeyenda(g2, izq, 82);

                g2.setColor(new Color(249, 251, 253));
                g2.fillRect(izq, sup, w, h);
                g2.setStroke(new BasicStroke(1f));
                g2.setFont(new Font("SansSerif", Font.PLAIN, 12));
                for (int i = 0; i <= divisionesY; i++) {
                    double valor = i * pasoY;
                    int y = base - (int) Math.round(h * valor / maxY);
                    g2.setColor(REJILLA);
                    g2.drawLine(izq, y, izq + w, y);
                    g2.setColor(TEXTO);
                    String etiqueta = numero(valor, pasoY);
                    g2.drawString(etiqueta, izq - 10 - g2.getFontMetrics().stringWidth(etiqueta), y + 4);
                    g2.drawLine(izq - 4, y, izq, y);
                }
                for (int i = 0; i <= divisionesX; i++) {
                    double valor = maxX * i / divisionesX;
                    int x = izq + (int) Math.round(w * valor / maxX);
                    g2.setColor(REJILLA);
                    g2.drawLine(x, sup, x, base);
                    g2.setColor(TEXTO);
                    centrar(g2, numero(valor, maxX / divisionesX), x, base + 21);
                    g2.drawLine(x, base, x, base + 4);
                }

                Graphics2D datos = (Graphics2D) g2.create();
                datos.clip(new Rectangle2D.Double(izq, sup, w + 1, h + 1));
                for (Serie s : series) {
                    double anchoPx = (double) w / s.densidades.length;
                    for (int i = 0; i < s.densidades.length; i++) {
                        double alto = h * s.densidades[i] / maxY;
                        Rectangle2D barra = new Rectangle2D.Double(izq + i * anchoPx + 0.4,
                                base - alto, Math.max(0.5, anchoPx - 0.8), alto);
                        datos.setColor(transparente(s.color, comparativa ? 75 : 145));
                        datos.fill(barra);
                        datos.setColor(transparente(s.color, comparativa ? 120 : 215));
                        datos.setStroke(new BasicStroke(0.7f));
                        datos.draw(barra);
                    }
                }
                // Curvas al final para que ninguna barra las tape.
                for (Serie s : series) {
                    datos.setColor(comparativa ? s.color : ROJO);
                    datos.setStroke(new BasicStroke(2.6f, BasicStroke.CAP_ROUND,
                            BasicStroke.JOIN_ROUND));
                    Path2D curva = new Path2D.Double();
                    for (int i = 0; i < s.curvaX.length; i++) {
                        double px = izq + w * s.curvaX[i] / maxX;
                        double py = base - h * s.curvaY[i] / maxY;
                        if (i == 0) curva.moveTo(px, py); else curva.lineTo(px, py);
                    }
                    datos.draw(curva);
                }
                datos.dispose();

                g2.setColor(TEXTO);
                g2.setStroke(new BasicStroke(1.3f));
                g2.drawLine(izq, base, izq + w, base);
                g2.drawLine(izq, sup, izq, base);
                g2.setFont(new Font("SansSerif", Font.BOLD, 13));
                centrar(g2, etiquetaX, izq + w / 2, base + 43);
                Graphics2D vertical = (Graphics2D) g2.create();
                vertical.rotate(-Math.PI / 2, 22, sup + h / 2.0);
                centrar(vertical, "Densidad de probabilidad", 22, sup + h / 2);
                vertical.dispose();

                g2.setFont(new Font("SansSerif", Font.PLAIN, 11));
                g2.setColor(new Color(77, 91, 107));
                String nota = "Densidad = frecuencia / (N × ancho del intervalo).";
                if (!comparativa && series.get(0).visibles < series.get(0).total) {
                    Serie s = series.get(0);
                    nota += "  En el rango: " + s.visibles + "/" + s.total + ".";
                } else if (comparativa) {
                    nota += "  Leyenda: datos visibles / total; rango 0–" + numero(maxX, 1) + ".";
                }
                g2.drawString(nota, izq, getHeight() - 19);
            } finally {
                g2.dispose();
            }
        }

        private void dibujarLeyenda(Graphics2D g2, int x, int y) {
            g2.setFont(new Font("SansSerif", Font.PLAIN, 12));
            for (Serie s : series) {
                g2.setColor(transparente(s.color, 145));
                g2.fillRect(x, y - 10, 15, 12);
                g2.setColor(s.color);
                g2.drawRect(x, y - 10, 15, 12);
                g2.setColor(TEXTO);
                String etiqueta = s.nombre;
                if (comparativa) etiqueta += " (" + s.visibles + "/" + s.total + ")";
                g2.drawString(etiqueta, x + 22, y);
                x += 22 + g2.getFontMetrics().stringWidth(etiqueta) + 22;
            }
            if (!comparativa) {
                g2.setColor(ROJO);
                g2.setStroke(new BasicStroke(2.6f));
                g2.drawLine(x, y - 4, x + 22, y - 4);
                g2.setColor(TEXTO);
                g2.drawString("Densidad teórica", x + 29, y);
            }
        }
    }

    private static Color transparente(Color c, int alfa) {
        return new Color(c.getRed(), c.getGreen(), c.getBlue(), alfa);
    }

    private static void centrar(Graphics2D g, String texto, int x, int y) {
        FontMetrics fm = g.getFontMetrics();
        g.drawString(texto, x - fm.stringWidth(texto) / 2, y);
    }

    private static double pasoAgradable(double valor) {
        if (!(valor > 0)) return 1;
        double potencia = Math.pow(10, Math.floor(Math.log10(valor)));
        double escala = valor / potencia;
        double paso = escala <= 1 ? 1 : escala <= 2 ? 2 : escala <= 2.5 ? 2.5 : escala <= 5 ? 5 : 10;
        return paso * potencia;
    }

    private static String numero(double valor, double paso) {
        int decimales = 0;
        while (decimales < 8 && Math.abs(paso * Math.pow(10, decimales)
                - Math.rint(paso * Math.pow(10, decimales))) > 1e-8) decimales++;
        return String.format(Locale.ROOT, "%." + decimales + "f", valor).trim();
    }
}
