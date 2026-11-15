class GeneradorAleatorio:
    """Generador congruencial lineal de 32 bits compartido con Java."""

    MODULO = 2**32
    MULTIPLICADOR = 1_664_525
    INCREMENTO = 1_013_904_223

    def __init__(self, semilla: int):
        self.estado = semilla % self.MODULO

    def siguiente(self) -> float:
        self.estado = (
            self.MULTIPLICADOR * self.estado + self.INCREMENTO
        ) % self.MODULO
        return self.estado / self.MODULO
