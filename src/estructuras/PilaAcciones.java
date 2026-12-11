package estructuras;

import modelos.Accion;

/**
 * Pila LIFO de acciones del administrador (Unidad 3).
 * Implementada con nodos enlazados propios, sin usar java.util.Stack.
 */
public class PilaAcciones {
    private NodoAccion cima;
    private int tamano;

    private class NodoAccion {
        Accion accion;
        NodoAccion abajo;

        NodoAccion(Accion accion, NodoAccion abajo) {
            this.accion = accion;
            this.abajo = abajo;
        }
    }

    public PilaAcciones() {
        this.cima = null;
        this.tamano = 0;
    }

    // Apila una acción en la cima. Costo O(1).
    public void apilar(Accion accion) {
        cima = new NodoAccion(accion, cima);
        tamano++;
    }

    // Desapila la última acción. Costo O(1).
    public Accion desapilar() {
        if (cima == null) {
            return null;
        }
        Accion accion = cima.accion;
        cima = cima.abajo;
        tamano--;
        return accion;
    }

    public Accion verCima() {
        return cima == null ? null : cima.accion;
    }

    public boolean estaVacia() {
        return cima == null;
    }

    public int getTamano() {
        return tamano;
    }
}
