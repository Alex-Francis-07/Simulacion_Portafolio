from dataclasses import dataclass


@dataclass(frozen=True)
class Resultado:
    n: int
    dentro: int
    pi_estimado: float
    error_absoluto: float
