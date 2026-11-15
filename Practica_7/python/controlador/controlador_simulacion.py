from statistics import median
from time import perf_counter_ns

from modelo.monte_carlo import simular
from vista.vista_consola import mostrar_encabezado, mostrar_resultado

TAMANOS = (1_000, 10_000, 100_000, 1_000_000)
SEMILLA = 12_345
REPETICIONES = 5
CALENTAMIENTOS = 3


def ejecutar() -> None:
    for _ in range(CALENTAMIENTOS):
        simular(100_000, SEMILLA)

    mostrar_encabezado()
    for n in TAMANOS:
        tiempos_ns = []
        for _ in range(REPETICIONES):
            inicio = perf_counter_ns()
            resultado = simular(n, SEMILLA)
            tiempos_ns.append(perf_counter_ns() - inicio)

        mostrar_resultado(resultado, median(tiempos_ns) / 1_000_000)
