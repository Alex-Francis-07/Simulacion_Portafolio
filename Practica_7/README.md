# Práctica 7 de Simulación · Estimar π por Monte Carlo

## Ejecutar en Ubuntu

Se requiere Python 3.8 o posterior y JDK 17 o posterior. El código utiliza las
bibliotecas estándar de ambos lenguajes. Si faltan las herramientas, en Ubuntu
puedes instalarlas con:

```bash
sudo apt update
sudo apt install python3 openjdk-17-jdk unzip
```

Desde la carpeta donde descargaste el ZIP:

```bash
unzip Practica_7_MonteCarlo_Linux.zip
cd Practica_7_MonteCarlo
bash ejecutar.sh
```

El script compila Java en una carpeta temporal, ejecuta los dos programas,
comprueba que coincidan el conteo, el valor de π y el error para las cuatro
muestras, e imprime la tabla comparativa. También crea `comparacion.csv` con los
datos de tu ejecución. Si existe `../venv/bin/python`, usa ese entorno.
Puedes elegir otro intérprete con `PYTHON=/ruta/al/python bash ejecutar.sh`.

### Ejecutar cada versión por separado

Desde la carpeta `Practica_7_MonteCarlo`:

```bash
python3 -B python/main.py
javac --release 17 -encoding UTF-8 -d java/build java/src/simulacion/Main.java java/src/simulacion/*/*.java
java -cp java/build simulacion.Main
```

## Modelo, vista y controlador

| Capa | Python | Java | Función |
| --- | --- | --- | --- |
| Entrada | `main.py` | `Main.java` | Inicia el controlador. |
| Modelo | `modelo/` | `simulacion/modelo/` | Genera puntos, cuenta los aciertos y calcula la estimación y el error. |
| Vista | `vista/` | `simulacion/vista/` | Imprime las mediciones de cada programa como CSV. |
| Controlador | `controlador/` | `simulacion/controlador/` | Ejecuta el modelo para los cuatro tamaños, cronometra y envía los resultados a la vista. |

## Cómo funciona

Las coordenadas `x` e `y` están en [0, 1). Cada punto cuenta como acierto si
`x*x + y*y <= 1`. Se calcula `pi_estimado = 4 * puntos_dentro / N` y
`error_absoluto = abs(pi_estimado - pi)`.

Python y Java usan el mismo generador congruencial lineal de 32 bits y la
semilla 12345. El generador se reinicia en cada corrida, por lo que las muestras
pequeñas son prefijos de las grandes y ambos lenguajes procesan las mismas
coordenadas para cada tamaño.

Se prueban 1 000, 10 000, 100 000 y 1 000 000 de puntos. Cada tiempo es la
mediana de cinco corridas, después de tres calentamientos de 100 000 puntos
por proceso. Las cinco corridas repiten la misma muestra para medir el tiempo.
Se cronometra la simulación completa, incluida la generación de puntos. La
compilación, el arranque del intérprete o de la JVM y la impresión se quedan
fuera del cronometraje. Los tiempos corresponden al equipo y a la ejecución
usados en la demostración.

Para analizar el resultado, identifica la fila con menor error a partir del
CSV y compara los tiempos por cada tamaño. Al aumentar N suele mejorar la
precisión, aunque el error de una ejecución concreta puede subir entre dos
tamaños. Esta práctica reproduce una misma secuencia en ambos lenguajes para
comparar las implementaciones.
