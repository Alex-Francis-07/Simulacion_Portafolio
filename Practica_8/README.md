# Práctica 8 — Generación de variables aleatorias mediante la Transformada Inversa

Universidad Nacional de Loja — Carrera de Computación  
Asignatura: Simulación | Unidad 2

## 1. Descripción del proyecto

Implementación del método de la Transformada Inversa en Python y Java para generar variables aleatorias con distribución exponencial a partir de números aleatorios uniformes. El proyecto permite comparar las muestras generadas con sus distribuciones teóricas mediante gráficas y medidas estadísticas.

## 2. Tecnologías utilizadas

- **Python:** NumPy, Pandas y Matplotlib.
- **Java:** JDK, Swing y Graphics2D.
- **Arquitectura:** Modelo–Vista–Controlador (MVC).

## 3. Requisitos

- Python 3.12 o superior.
- JDK 21 recomendado.
- pip para instalar las dependencias de Python.
- Entorno gráfico para visualizar las gráficas.

## 4. Instalación

Ejecutar los comandos desde la carpeta raíz de la práctica (`Practica_8`).

### Python

1. Crear un entorno virtual:

   ```bash
   python -m venv venv
   ```

2. Activar el entorno virtual:

   ```bash
   # Linux y macOS (Bash/Zsh)
   source venv/bin/activate
   ```

   ```powershell
   # Windows (PowerShell)
   .\venv\Scripts\Activate.ps1
   ```

3. Instalar las dependencias:

   ```bash
   python -m pip install -r python/requirements.txt
   ```

### Java

Verificar que el JDK esté instalado:

```bash
java --version
javac --version
```

No se requieren librerías externas de Java.

## 5. Ejecución

### Python

```bash
python python/Main.py
```

Cerrar cada ventana de Matplotlib para continuar con la siguiente etapa de la simulación.

### Java

1. Crear el directorio de compilación si no existe:

   ```bash
   mkdir java/bin
   ```

2. Compilar el código fuente:

   ```bash
   javac -encoding UTF-8 -sourcepath java/src -d java/bin java/src/simulacion/Main.java
   ```

3. Ejecutar el programa:

   ```bash
   java -cp java/bin simulacion.Main
   ```

## 6. Estructura del proyecto

```text
Practica_8/
├── python/
│   ├── Main.py
│   ├── requirements.txt
│   ├── modelo/
│   ├── controlador/
│   └── vista/
├── java/
│   └── src/
│       └── simulacion/
│           ├── Main.java
│           ├── modelo/
│           ├── controlador/
│           └── vista/
└── README.md
```

- `modelo/`: generación de variables aleatorias y cálculos estadísticos.
- `controlador/`: coordinación de los algoritmos de simulación.
- `vista/`: presentación de resultados en consola y generación de gráficas.
- `Main.py` y `Main.java`: puntos de entrada de cada implementación.

## 7. Resultados

Ambas implementaciones presentan:

- Generación de 10 000 números aleatorios uniformes en (0, 1).
- Media y varianza de la muestra uniforme.
- Generación de variables exponenciales mediante `X = -ln(1 - U) / λ`.
- Primeros diez valores exponenciales generados para λ = 0.5.
- Histograma uniforme y comparación con la densidad teórica.
- Histograma exponencial y curva de densidad teórica.
- Comparación de medias, varianzas y errores porcentuales.
- Gráfica comparativa para λ = 0.5, 1.0 y 2.0.

### Valores teóricos de la distribución exponencial

| λ | Media | Varianza |
|---:|---:|---:|
| 0.5 | 2.00 | 4.00 |
| 1.0 | 1.00 | 1.00 |
| 2.0 | 0.50 | 0.25 |

Los resultados experimentales pueden variar entre ejecuciones debido a la generación aleatoria de las muestras.
