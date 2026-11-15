from modelo.resultado import Resultado


def mostrar_encabezado() -> None:
    print("n,puntos_dentro,pi_estimado,error_absoluto,tiempo_ms")


def mostrar_resultado(resultado: Resultado, tiempo_ms: float) -> None:
    print(
        f"{resultado.n},{resultado.dentro},{resultado.pi_estimado:.10f},"
        f"{resultado.error_absoluto:.10f},{tiempo_ms:.6f}"
    )
