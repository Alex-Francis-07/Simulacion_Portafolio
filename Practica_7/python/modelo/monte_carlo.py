from math import pi

from modelo.generador_aleatorio import GeneradorAleatorio
from modelo.resultado import Resultado


def simular(n: int, semilla: int) -> Resultado:
    generador = GeneradorAleatorio(semilla)
    dentro = 0

    for _ in range(n):
        x = generador.siguiente()
        y = generador.siguiente()
        if x * x + y * y <= 1.0:
            dentro += 1

    pi_estimado = 4.0 * dentro / n
    return Resultado(n, dentro, pi_estimado, abs(pi_estimado - pi))
