package estructuras;

import modelos.Libro;

/**
 * Árbol AVL del catálogo (Unidad 4).
 * Mantiene los libros ordenados por título y se auto-balancea con rotaciones.
 */
public class ArbolAVL {
    private NodoArbol raiz;
    private int cantidad;
    private int rotaciones;

    public ArbolAVL() {
        this.raiz = null;
        this.cantidad = 0;
        this.rotaciones = 0;
    }

    // Devuelve la altura de un nodo (0 si es nulo).
    private int altura(NodoArbol nodo) {
        return nodo == null ? 0 : nodo.altura;
    }

    // Rotación simple a la derecha (caso LL).
    private NodoArbol rotacionDerecha(NodoArbol y) {
        NodoArbol x = y.izquierdo;
        NodoArbol t2 = x.derecho;

        x.derecho = y;
        y.izquierdo = t2;

        y.altura = Math.max(altura(y.izquierdo), altura(y.derecho)) + 1;
        x.altura = Math.max(altura(x.izquierdo), altura(x.derecho)) + 1;
        rotaciones++;
        return x;
    }

    // Rotación simple a la izquierda (caso RR).
    private NodoArbol rotacionIzquierda(NodoArbol x) {
        NodoArbol y = x.derecho;
        NodoArbol t2 = y.izquierdo;

        y.izquierdo = x;
        x.derecho = t2;

        x.altura = Math.max(altura(x.izquierdo), altura(x.derecho)) + 1;
        y.altura = Math.max(altura(y.izquierdo), altura(y.derecho)) + 1;
        rotaciones++;
        return y;
    }

    // Factor de equilibrio: altura izquierda - altura derecha.
    private int obtenerBalance(NodoArbol nodo) {
        return nodo == null ? 0 : altura(nodo.izquierdo) - altura(nodo.derecho);
    }

    // Inserta un libro; si el título ya existe, se ignora.
    public void insertar(Libro libro) {
        if (buscar(libro.getTitulo()) != null) {
            return;
        }
        raiz = insertarRec(raiz, libro);
        cantidad++;
    }

    private NodoArbol insertarRec(NodoArbol nodo, Libro libro) {
        if (nodo == null) {
            return new NodoArbol(libro);
        }

        int comparacion = libro.getTitulo().compareToIgnoreCase(nodo.libro.getTitulo());
        if (comparacion < 0) {
            nodo.izquierdo = insertarRec(nodo.izquierdo, libro);
        } else if (comparacion > 0) {
            nodo.derecho = insertarRec(nodo.derecho, libro);
        } else {
            return nodo; // título duplicado
        }

        nodo.altura = 1 + Math.max(altura(nodo.izquierdo), altura(nodo.derecho));
        int balance = obtenerBalance(nodo);

        // Caso LL
        if (balance > 1 && libro.getTitulo().compareToIgnoreCase(nodo.izquierdo.libro.getTitulo()) < 0) {
            return rotacionDerecha(nodo);
        }
        // Caso RR
        if (balance < -1 && libro.getTitulo().compareToIgnoreCase(nodo.derecho.libro.getTitulo()) > 0) {
            return rotacionIzquierda(nodo);
        }
        // Caso LR
        if (balance > 1 && libro.getTitulo().compareToIgnoreCase(nodo.izquierdo.libro.getTitulo()) > 0) {
            nodo.izquierdo = rotacionIzquierda(nodo.izquierdo);
            return rotacionDerecha(nodo);
        }
        // Caso RL
        if (balance < -1 && libro.getTitulo().compareToIgnoreCase(nodo.derecho.libro.getTitulo()) < 0) {
            nodo.derecho = rotacionDerecha(nodo.derecho);
            return rotacionIzquierda(nodo);
        }

        return nodo;
    }

    // Busca un libro por título sin distinguir mayúsculas. Costo O(log n).
    public Libro buscar(String titulo) {
        return buscarRec(raiz, titulo);
    }

    private Libro buscarRec(NodoArbol nodo, String titulo) {
        if (nodo == null) {
            return null;
        }
        int comparacion = titulo.compareToIgnoreCase(nodo.libro.getTitulo());
        if (comparacion == 0) {
            return nodo.libro;
        }
        if (comparacion < 0) {
            return buscarRec(nodo.izquierdo, titulo);
        }
        return buscarRec(nodo.derecho, titulo);
    }

    // Muestra el catálogo ordenado alfabéticamente con recorrido InOrden.
    public void mostrarCatalogo() {
        if (raiz == null) {
            System.out.println("El catálogo está vacío.");
            return;
        }
        System.out.println("--- CATÁLOGO ORDENADO POR TÍTULO (InOrden) ---");
        inOrden(raiz);
    }

    private void inOrden(NodoArbol nodo) {
        if (nodo != null) {
            inOrden(nodo.izquierdo);
            System.out.println(nodo.libro.toString());
            inOrden(nodo.derecho);
        }
    }

    // Actualiza precio y stock de un libro cuando cambia el inventario.
    public void actualizarDatos(String sku, double precio, int stock) {
        actualizarRec(raiz, sku, precio, stock);
    }

    private void actualizarRec(NodoArbol nodo, String sku, double precio, int stock) {
        if (nodo == null) {
            return;
        }
        if (nodo.libro.getSku().equalsIgnoreCase(sku)) {
            nodo.libro.setPrecio(precio);
            nodo.libro.setStock(stock);
        }
        actualizarRec(nodo.izquierdo, sku, precio, stock);
        actualizarRec(nodo.derecho, sku, precio, stock);
    }

    public int getAltura() {
        return altura(raiz);
    }

    public int getCantidad() {
        return cantidad;
    }

    public int getRotaciones() {
        return rotaciones;
    }

    public String getTituloRaiz() {
        return raiz == null ? "(vacío)" : raiz.libro.getTitulo();
    }
}
