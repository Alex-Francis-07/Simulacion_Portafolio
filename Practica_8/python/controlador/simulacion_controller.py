import numpy as np
from modelo import GeneradorVariables, AnalizadorEstadistico
from vista import VistaConsola, VistaGrafica


class SimulacionController:
    """Orquesta la ejecución secuencial de los 5 algoritmos de la práctica."""

    def __init__(self) -> None:
        self.generador = GeneradorVariables()
        self.analizador = AnalizadorEstadistico()
        self.vista_consola = VistaConsola()
        self.vista_grafica = VistaGrafica()

    def ejecutar_practica(self) -> None:
        # 1. Generación de variables aleatorias uniformes (N = 10000)
        n = 10000
        u = self.generador.generar_uniformes(n)
        stats_u = self.analizador.calcular_estadisticas_uniforme(u)
        self.vista_consola.mostrar_resultados_uniforme(stats_u, n)
        self.vista_grafica.graficar_histograma_uniforme(u)

        # 2. Aplicación de la Transformada Inversa (lambda = 0.5)
        lambda_base = 0.5
        x_base = self.generador.aplicar_transformada_inversa(u, lambda_base)
        self.vista_consola.mostrar_primeros_valores(x_base, lambda_base, cantidad=10)

        # 3. Construcción del histograma y comparación teórica
        x_teorico = np.linspace(0.0, float(np.max(x_base)), 400)
        y_teorico = self.analizador.calcular_densidad_teorica(x_teorico, lambda_base)
        self.vista_grafica.graficar_exponencial_vs_teorica(x_base, x_teorico, y_teorico, lambda_base)

        # 4. Comparación de medidas estadísticas para lambda = 0.5
        stats_base = self.analizador.comparar_estadisticas(x_base, lambda_base)
        self.vista_consola.mostrar_comparacion_estadistica(stats_base)

        # 5. Experimentación con diferentes valores de lambda = [0.5, 1.0, 2.0]
        tasas = [0.5, 1.0, 2.0]
        muestras_por_lambda = {}
        tabla_resultados = []

        for lambd in tasas:
            x_actual = self.generador.aplicar_transformada_inversa(u, lambd)
            muestras_por_lambda[lambd] = x_actual
            tabla_resultados.append(self.analizador.comparar_estadisticas(x_actual, lambd))

        self.vista_consola.mostrar_tabla_resultados_esperados(tabla_resultados)
        self.vista_grafica.graficar_comparacion_lambdas(muestras_por_lambda)