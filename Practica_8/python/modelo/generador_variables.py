import numpy as np


class GeneradorVariables:
    """Implementa los Algoritmos 1 y 2 de la guía de simulación."""

    def generar_uniformes(self, n: int = 10000) -> np.ndarray:
        """
        ALGORITMO Generar_Uniformes:
        Genera un vector U de tamaño N en el intervalo abierto (0, 1).
        """
        if n <= 0:
            raise ValueError("El tamaño de muestra N debe ser mayor que cero.")

        u = np.empty(n, dtype=float)
        rng = np.random.default_rng()

        for i in range(n):
            valor = rng.random()
            while valor <= 0.0 or valor >= 1.0:
                valor = rng.random()
            u[i] = valor

        return u

    def aplicar_transformada_inversa(self, u: np.ndarray, lambd: float) -> np.ndarray:
        """
        ALGORITMO Transformada_Inversa:
        Aplica X = -ln(1 - U) / lambda verificando que lambda > 0.
        """
        if lambd <= 0:
            raise ValueError("El parámetro lambda debe ser mayor que cero.")

        x = np.empty(len(u), dtype=float)
        for i, valor_u in enumerate(u):
            x[i] = -np.log(1.0 - valor_u) / lambd

        return x