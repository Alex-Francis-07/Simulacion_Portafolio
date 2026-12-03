import numpy as np
import pandas as pd


class VistaConsola:
    """Presenta resultados numéricos y tablas comparativas en consola."""

    def mostrar_resultados_uniforme(self, stats_u: dict, total_datos: int) -> None:
        print("=" * 65)
        print("1. GENERACIÓN DE VARIABLES ALEATORIAS UNIFORMES U(0,1)")
        print("=" * 65)
        print(f"Cantidad de datos generados : {total_datos}")
        print(f"Media experimental          : {stats_u['media_experimental']:.6f} (Teórica: {stats_u['media_teorica']:.6f})")
        print(f"Varianza experimental       : {stats_u['varianza_experimental']:.6f} (Teórica: {stats_u['varianza_teorica']:.6f})\n")

    def mostrar_primeros_valores(self, x: np.ndarray, lambd: float, cantidad: int = 10) -> None:
        print("=" * 65)
        print(f"2. TRANSFORMADA INVERSA - DISTRIBUCIÓN EXPONENCIAL (lambda = {lambd})")
        print("=" * 65)
        print(f"Cantidad de datos generados : {len(x)}")
        print(f"Primeros {cantidad} valores generados:")
        for i in range(min(cantidad, len(x))):
            print(f"  X[{i + 1}] = {x[i]:.6f}")
        print()

    def mostrar_comparacion_estadistica(self, stats: dict) -> None:
        print("=" * 65)
        print(f"4. COMPARACIÓN DE MEDIDAS ESTADÍSTICAS (lambda = {stats['lambda']})")
        print("=" * 65)
        print(f"Media experimental          : {stats['media_experimental']:.6f}")
        print(f"Media teórica (1/λ)         : {stats['media_teorica']:.6f}")
        print(f"Error porcentual media      : {stats['error_media_pct']:.4f}%")
        print("-" * 65)
        print(f"Varianza experimental       : {stats['varianza_experimental']:.6f}")
        print(f"Varianza teórica (1/λ²)     : {stats['varianza_teorica']:.6f}")
        print(f"Error porcentual varianza   : {stats['error_varianza_pct']:.4f}%\n")

    def mostrar_tabla_resultados_esperados(self, lista_resultados: list[dict]) -> None:
        print("=" * 80)
        print("6. TABLA COMPARATIVA DE RESULTADOS POR VALOR DE LAMBDA")
        print("=" * 80)
        df = pd.DataFrame(lista_resultados)
        df = df[
            [
                "lambda",
                "media_teorica",
                "media_experimental",
                "error_media_pct",
                "varianza_teorica",
                "varianza_experimental",
                "error_varianza_pct",
            ]
        ]
        df.columns = [
            "λ",
            "Media teórica",
            "Media experimental",
            "Error Media (%)",
            "Varianza teórica",
            "Varianza experimental",
            "Error Varianza (%)",
        ]
        print(df.to_string(index=False, float_format=lambda v: f"{v:.4f}"))
        print()