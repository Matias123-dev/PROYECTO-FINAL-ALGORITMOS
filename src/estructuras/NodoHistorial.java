package estructuras;

import modelos.Pedido;

/**
 * Nodo de la lista doblemente enlazada del historial.
 * Tiene enlace al siguiente y al anterior para recorrer en ambos sentidos.
 */
public class NodoHistorial {
    public Pedido pedido;
    public NodoHistorial siguiente;
    public NodoHistorial anterior;

    public NodoHistorial(Pedido pedido) {
        this.pedido = pedido;
        this.siguiente = null;
        this.anterior = null;
    }
}
