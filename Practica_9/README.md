# Práctica 9 — Método de aceptación-rechazo de Von Neumann

Universidad Nacional de Loja — Carrera de Computación  
Asignatura: Simulación | Unidad 2

## 1. Descripción

Generación de variables aleatorias mediante aceptación-rechazo para las densidades objetivo `f(x) = 2x` y `f(x) = 3x²`, en el intervalo [0,1]. Se comparan las eficiencias experimentales y teóricas para 1 000, 5 000 y 10 000 candidatos, y se analiza una propuesta alternativa.

## 2. Tecnologías

- Python: NumPy, SciPy y Matplotlib.
- Java: JDK, Graphics2D y Swing.
- Arquitectura Modelo–Vista–Controlador (MVC).

## 3. Requisitos

- Python 3.10 o superior y pip.
- JDK 17 o superior (JDK 21 recomendado).
- Entorno gráfico si se desea abrir las ventanas de resultados.

## 4. Instalación

Ejecutar los comandos desde la raíz de `Practica_9`.

### Python

Crear un entorno virtual:

```bash
python -m venv venv
```

Activarlo en Linux/macOS (Bash o Zsh):

```bash
source venv/bin/activate
```

En Windows (PowerShell):

```powershell
.\venv\Scripts\Activate.ps1
```

Instalar dependencias:

```bash
python -m pip install -r python/requirements.txt
```

### Java

Verificar el JDK:

```bash
java --version
javac --version
```

No requiere bibliotecas externas.

## 5. Ejecución

### Python

```bash
python python/Main.py
```

### Java

Compilar (Linux/macOS, Bash o Zsh):

```bash
mkdir -p java/bin
find java/src -name '*.java' -print0 | xargs -0 javac -encoding UTF-8 -d java/bin
```

Compilar (Windows PowerShell):

```powershell
New-Item -ItemType Directory -Force java/bin | Out-Null
$fuentes = Get-ChildItem java/src -Recurse -Filter *.java | ForEach-Object { $_.FullName }
javac -encoding UTF-8 -d java/bin $fuentes
```

Ejecutar:

```bash
java -cp java/bin simulacion.Main
```

### Opciones

Ambos programas guardan las gráficas PNG y el resumen CSV automáticamente. Para abrir las gráficas en ventanas o modificar la semilla:

```bash
python python/Main.py --mostrar --semilla 2026
java -cp java/bin simulacion.Main --mostrar --semilla 2026
```

La semilla predeterminada es 2026; los generadores de Python y Java son diferentes, por lo que sus muestras no tienen que coincidir.

## 6. Estructura del proyecto

```text
Practica_9/
├── python/
│   ├── controlador/
│   ├── modelo/
│   ├── vista/
│   ├── Main.py
│   └── requirements.txt
├── java/
│   └── src/simulacion/
│       ├── controlador/
│       ├── modelo/
│       ├── vista/
│       └── Main.java
├── resultados/
│   ├── python/
│   └── java/
├── Informe_Practica_9.pdf
├── .gitignore
└── README.md
```

- `modelo`: generación y análisis estadístico.
- `vista`: resultados en consola, CSV y gráficas.
- `controlador`: coordinación de los experimentos.
- `java/bin`: directorio generado al compilar; no contiene fuentes.

## 7. Resultados

Para cada lenguaje se realizan ocho experimentos: seis con propuesta uniforme y dos con la propuesta alternativa `g(x) = (1 + f(x))/2` para 10 000 candidatos. Esta última es una mezcla de uniforme y Beta(k,1), con `f(x) = k*x^(k-1)`.

| Densidad objetivo | M (uniforme) | Eficiencia teórica | M (mezcla) | Eficiencia teórica |
|---|---:|---:|---:|---:|
| 2x | 2 | 50 % | 4/3 | 75 % |
| 3x² | 3 | 33,33 % | 3/2 | 66,67 % |

Los resultados incluyen cantidades aceptadas y rechazadas, eficiencia, media, varianza y distancia KS descriptiva. Cada gráfica muestra los puntos aceptados/rechazados con su umbral, y el histograma de los aceptados junto a la densidad objetivo. El informe contiene el análisis y las preguntas de control.
