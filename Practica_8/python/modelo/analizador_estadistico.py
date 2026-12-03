import numpy as np


class AnalizadorEstadistico:
    """Implementa los Algoritmos 3 y 4 de la guía de simulación."""

    def calcular_estadisticas_uniforme(self, u: np.ndarray) -> dict:
        """Calcula media y varianza de U(0,1) para el Algoritmo 1."""
        return {
            "media_experimental": float(np.mean(u)),
            "varianza_experimental": float(np.var(u, ddof=1)),
            "media_teorica": 0.5,
            "varianza_teorica": 1.0 / 12.0,
        }

    def calcular_densidad_teorica(self, x_vals: np.ndarray, lambd: float) -> np.ndarray:
        """
        ALGORITMO Comparar_Distribuciones (cálculo de f(x)):
        Calcula f(x) = lambda * exp(-lambda * x) para cada punto x.
        """
        if lambd <= 0:
            raise ValueError("El parámetro lambda debe ser mayor que cero.")

        densidad = np.empty(len(x_vals), dtype=float)
        for i, x in enumerate(x_vals):
            densidad[i] = lambd * np.exp(-lambd * x)

        return densidad

    def comparar_estadisticas(self, muestra: np.ndarray, lambd: float) -> dict:
        """
        ALGORITMO Comparar_Estadisticas:
        Compara medidas experimentales contra las teóricas (1/lambda y 1/lambda^2)
        y calcula los errores porcentuales.
        """
        if lambd <= 0:
            raise ValueError("El parámetro lambda debe ser mayor que cero.")

        media_exp = float(np.mean(muestra))
        varianza_exp = float(np.var(muestra, ddof=1))

        media_teo = 1.0 / lambd
        varianza_teo = 1.0 / (lambd ** 2)

        error_media = abs(media_exp - media_teo) / media_teo * 100.0
        error_varianza = abs(varianza_exp - varianza_teo) / varianza_teo * 100.0

        return {
            "lambda": lambd,
            "media_teorica": media_teo,
            "media_experimental": media_exp,
            "error_media_pct": error_media,
            "varianza_teorica": varianza_teo,
            "varianza_experimental": varianza_exp,
            "error_varianza_pct": error_varianza,
        }