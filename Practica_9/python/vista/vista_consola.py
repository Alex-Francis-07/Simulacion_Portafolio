import csv
from modelo.analizador_estadistico import CAMPOS

def mostrar(filas, ruta):
    print('k  Propuesta     N       A       R      E (%)    Teórica (%)')
    for f in filas:
        print(f"{f['k']}  {f['propuesta']:10} {f['N']:6} {f['aceptados']:7} {f['rechazados']:7} {f['eficiencia']:9.2f} {f['teorica']:12.2f}")
    with (ruta/'resumen.csv').open('w', newline='', encoding='utf8') as archivo:
        escritor = csv.DictWriter(archivo, fieldnames=CAMPOS)
        escritor.writeheader()
        escritor.writerows(filas)
