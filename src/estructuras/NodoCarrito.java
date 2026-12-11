package estructuras;

import modelos.Libro;

/**
 * Nodo de la lista simplemente enlazada del carrito.
 * Guarda un libro y la referencia al siguiente nodo.
 */
public class NodoCarrito {
    public Libro libro;
    public NodoCarrito siguiente;

    public NodoCarrito(Libro libro) {
        this.libro = libro;
        this.siguiente = null;
    }
}
