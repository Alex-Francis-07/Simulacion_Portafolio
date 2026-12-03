import numpy as np
from dataclasses import dataclass

@dataclass
class Muestra:
    k: int
    propuesta: str
    m: float
    x: np.ndarray
    u: np.ndarray
    aceptados: np.ndarray

    def f(self, x):
        return self.k * np.asarray(x)**(self.k-1)

    def g(self, x):
        return np.ones_like(x) if self.propuesta == 'uniforme' else .5 + .5*self.f(x)

    def umbral(self, x):
        return self.f(x)/(self.m*self.g(x))


def generar(n, k, propuesta, rng):
    if n <= 0 or k not in (2, 3) or propuesta not in ('uniforme', 'mezcla'):
        raise ValueError('Parámetros inválidos')
    x = rng.random(n)
    m = float(k)
    if propuesta == 'mezcla':
        # Mezcla equiprobable de U(0,1) y Beta(k,1).
        elegir = rng.random(n) < .5
        x[elegir] = x[elegir]**(1/k)
        m = 2*k/(k+1)
    u = rng.random(n)
    g = 1 if propuesta == 'uniforme' else .5 + .5*k*x**(k-1)
    aceptados = u <= k*x**(k-1)/(m*g)
    return Muestra(k, propuesta, m, x, u, aceptados)
