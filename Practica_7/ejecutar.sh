#!/usr/bin/env bash
set -euo pipefail

cd -- "$(dirname -- "${BASH_SOURCE[0]}")"

python_bin="${PYTHON:-python3}"
if [[ -z "${PYTHON:-}" && -x ../venv/bin/python ]]; then
    python_bin=../venv/bin/python
fi

if ! command -v "$python_bin" >/dev/null; then
    printf 'Se necesita Python 3.\n' >&2
    exit 1
fi
if ! command -v java >/dev/null; then
    printf 'Se necesita JDK 17 o posterior.\n' >&2
    exit 1
fi

compilar_java=(javac --release 17)
if ! command -v javac >/dev/null; then
    compilar_java=(java --module jdk.compiler/com.sun.tools.javac.Main)
    if ! "${compilar_java[@]}" -version >/dev/null 2>&1; then
        printf 'Se necesita el compilador del JDK 17 o posterior.\n' >&2
        exit 1
    fi
    compilar_java+=(-source 17 -target 17 -Xlint:-options)
fi

temporal=$(mktemp -d)
trap 'rm -rf -- "$temporal"' EXIT

"${compilar_java[@]}" -encoding UTF-8 -d "$temporal/clases" \
    java/src/simulacion/Main.java java/src/simulacion/*/*.java

"$python_bin" -B python/main.py > "$temporal/resultados_python.csv"
java -cp "$temporal/clases" simulacion.Main > "$temporal/resultados_java.csv"

# Los primeros cuatro campos deben coincidir. Los tiempos se guardan aparte.
paste -d ',' "$temporal/resultados_python.csv" "$temporal/resultados_java.csv" |
    awk -F ',' '
        NR == 1 {
            print "N,puntos_dentro,pi_estimado,error_absoluto,tiempo_python_ms,tiempo_java_ms"
            next
        }
        NF != 10 || $1 != $6 || $2 != $7 || $3 != $8 || $4 != $9 {
            print "Los resultados de Python y Java difieren en la fila " (NR - 1) "." > "/dev/stderr"
            exit 1
        }
        { print $1 "," $2 "," $3 "," $4 "," $5 "," $10 }
        END { if (NR != 5) exit 1 }
    ' > "$temporal/comparacion.csv"

cp -- "$temporal/resultados_python.csv" "$temporal/resultados_java.csv" \
    "$temporal/comparacion.csv" .
awk -F ',' '
    NR == 1 {
        printf "%10s %14s %14s %14s %14s %14s\n",
            "N", "Dentro", "Pi estimado", "Error absoluto", "Python (ms)", "Java (ms)"
        next
    }
    { printf "%10s %14s %14s %14s %14s %14s\n", $1, $2, $3, $4, $5, $6 }
' comparacion.csv
printf '\nResultados guardados en resultados_python.csv, resultados_java.csv y comparacion.csv\n'
