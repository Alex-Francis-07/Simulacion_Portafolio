import numpy as np
from modelo.generador_variables import generar
from modelo.analizador_estadistico import analizar
from vista.vista_consola import mostrar
from vista.vista_grafica import graficar, finalizar

def ejecutar(ruta, semilla=2026, ver=False):
    ruta.mkdir(parents=True, exist_ok=True)
    rng = np.random.default_rng(semilla)
    filas = []
    for k in (2, 3):
        for propuesta, n in [('uniforme',1000),('uniforme',5000),('uniforme',10000),('mezcla',10000)]:
            m = generar(n, k, propuesta, rng)
            filas.append(analizar(m))
            graficar(m, ruta, ver)
    mostrar(filas, ruta)
    finalizar(ver)
