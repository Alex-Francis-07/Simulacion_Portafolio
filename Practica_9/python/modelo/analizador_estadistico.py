import numpy as np
from scipy.stats import kstest

CAMPOS = ['k','propuesta','N','M','aceptados','rechazados','eficiencia','teorica','media','media_teorica','varianza','varianza_teorica','ks_D']

def analizar(m):
    a = m.x[m.aceptados]
    n = len(m.x)
    k = m.k
    return dict(k=k, propuesta=m.propuesta, N=n, M=m.m, aceptados=len(a),
                rechazados=n-len(a), eficiencia=100*len(a)/n, teorica=100/m.m,
                media=float(np.mean(a)) if len(a) else float('nan'), media_teorica=k/(k+1),
                varianza=float(np.var(a)) if len(a) else float('nan'),
                varianza_teorica=k/((k+1)**2*(k+2)),
                ks_D=float(kstest(a, lambda x: x**k).statistic) if len(a) else float('nan'))
