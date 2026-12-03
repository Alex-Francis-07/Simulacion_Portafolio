import numpy as np
import matplotlib.pyplot as plt

def graficar(m, ruta, mostrar=False):
    x = np.linspace(0, 1, 401)
    a = m.aceptados
    fig, (ax, bx) = plt.subplots(1, 2, figsize=(11, 4.6), layout='constrained')
    ax.scatter(m.x[~a], m.u[~a], s=5, alpha=.35, color='#c64d4d', label='Rechazados')
    ax.scatter(m.x[a], m.u[a], s=5, alpha=.35, color='#159477', label='Aceptados')
    ax.plot(x, m.umbral(x), color='#172f50', lw=2, label='f(x)/(M g(x))')
    ax.set(xlim=(0,1), ylim=(0,1), xlabel='Candidato X', ylabel='Uniforme U', title='Decisión de aceptación')
    ax.legend(loc='upper left', fontsize=8)
    if a.any():
        bx.hist(m.x[a], bins=np.linspace(0,1,21), density=True, color='#72acd3', edgecolor='white', label='Muestra aceptada')
    bx.plot(x, m.f(x), color='#bc3838', lw=2, label='Densidad teórica f(x)')
    bx.set(xlim=(0,1), ylim=(0,None), xlabel='Variable X', ylabel='Densidad', title='Histograma y curva objetivo')
    bx.legend(loc='upper left', fontsize=8)
    for p in (ax,bx): p.grid(alpha=.2); p.set_axisbelow(True)
    fig.suptitle(f'k={m.k} | {m.propuesta} | N={len(a):,} | E={100*a.mean():.2f}% (teórica {100/m.m:.2f}%)')
    fig.savefig(ruta/f'k{m.k}_{m.propuesta}_{len(a)}.png', dpi=150)
    if not mostrar: plt.close(fig)

def finalizar(mostrar):
    if mostrar: plt.show()
