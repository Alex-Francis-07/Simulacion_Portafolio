import numpy as np
import matplotlib.pyplot as plt


class VistaGrafica:
    """Genera las visualizaciones requeridas en los Algoritmos 1, 3 y 5."""

    def graficar_histograma_uniforme(self, u: np.ndarray) -> None:
        """Algoritmo 1: Histograma de la variable uniforme U(0,1)."""
        plt.figure(figsize=(8, 5))
        plt.hist(u, bins=30, density=True, color="#4A90E2", edgecolor="black", alpha=0.75, label="Muestra U(0,1)")
        plt.axhline(1.0, color="red", linestyle="--", linewidth=2, label="Densidad teórica f(u) = 1")
        plt.title("Histograma de Variables Aleatorias Uniformes U(0,1)")
        plt.xlabel("Valor u")
        plt.ylabel("Densidad")
        plt.legend()
        plt.grid(alpha=0.3)
        plt.tight_layout()
        plt.show()

    def graficar_exponencial_vs_teorica(
        self, x: np.ndarray, x_teorico: np.ndarray, y_teorico: np.ndarray, lambd: float
    ) -> None:
        """Algoritmo 3: Histograma empírico de X superpuesto con f(x) = lambda * exp(-lambda * x)."""
        plt.figure(figsize=(8, 5))
        plt.hist(
            x,
            bins=40,
            density=True,
            color="#50B88E",
            edgecolor="black",
            alpha=0.65,
            label=f"Histograma empírico (λ = {lambd})",
        )
        plt.plot(
            x_teorico,
            y_teorico,
            color="#D0021B",
            linewidth=2.2,
            label=f"Densidad teórica f(x) = {lambd}e^(-{lambd}x)",
        )
        plt.title(f"Distribución Exponencial: Empírica vs. Teórica (λ = {lambd})")
        plt.xlabel("x")
        plt.ylabel("Densidad de probabilidad f(x)")
        plt.legend()
        plt.grid(alpha=0.3)
        plt.tight_layout()
        plt.show()

    def graficar_comparacion_lambdas(self, resultados_lambdas: dict[float, np.ndarray]) -> None:
        """Algoritmo 5: Gráfica comparativa para tasas = [0.5, 1.0, 2.0]."""
        plt.figure(figsize=(9, 5.5))
        colores = ["#1f77b4", "#ff7f0e", "#2ca02c"]

        for idx, (lambd, muestra_x) in enumerate(resultados_lambdas.items()):
            color = colores[idx % len(colores)]
            plt.hist(
                muestra_x,
                bins=45,
                density=True,
                alpha=0.35,
                color=color,
                edgecolor=color,
                label=f"Histograma λ = {lambd}",
            )
            x_linea = np.linspace(0, np.percentile(muestra_x, 99), 300)
            y_linea = lambd * np.exp(-lambd * x_linea)
            plt.plot(x_linea, y_linea, color=color, linewidth=2, linestyle="--", label=f"Teórica λ = {lambd}")

        plt.title("Comparación de la Distribución Exponencial para Diferentes Valores de λ")
        plt.xlabel("x")
        plt.ylabel("Densidad f(x)")
        plt.xlim(0, 10)
        plt.legend()
        plt.grid(alpha=0.3)
        plt.tight_layout()
        plt.show()