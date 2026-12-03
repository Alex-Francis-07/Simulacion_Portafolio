import argparse
from pathlib import Path
from controlador.simulacion_controller import ejecutar

if __name__ == '__main__':
    p = argparse.ArgumentParser(description='Método de aceptación-rechazo')
    p.add_argument('--semilla', type=int, default=2026)
    p.add_argument('--mostrar', action='store_true', help='Abrir las gráficas en ventanas')
    a = p.parse_args()
    ejecutar(Path(__file__).resolve().parent.parent/'resultados'/'python', a.semilla, a.mostrar)
