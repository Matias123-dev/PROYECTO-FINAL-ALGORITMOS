package estructuras;

import modelos.Libro;

/**
 * Nodo del árbol AVL.
 * Guarda el libro, los hijos izquierdo/derecho y la altura del nodo.
 */
public class NodoArbol {
    public Libro libro;
    public NodoArbol izquierdo;
    public NodoArbol derecho;
    public int altura;

    public NodoArbol(Libro libro) {
        this.libro = libro;
        this.izquierdo = null;
        this.derecho = null;
        this.altura = 1; // una hoja tiene altura 1
    }
}
