package estructuras;

import modelos.Libro;

/**
 * Lista simplemente enlazada del carrito de compras (Unidad 2).
 * Permite agregar, quitar y recorrer libros sin un tamaño fijo.
 */
public class ListaCarrito {
    private NodoCarrito inicio;

    public ListaCarrito() {
        this.inicio = null;
    }

    // Agrega un libro al final de la lista. Costo O(n).
    public void agregarLibro(Libro libro) {
        NodoCarrito nuevo = new NodoCarrito(libro);
        if (inicio == null) {
            inicio = nuevo;
        } else {
            NodoCarrito actual = inicio;
            while (actual.siguiente != null) {
                actual = actual.siguiente;
            }
            actual.siguiente = nuevo;
        }
        System.out.println("Libro agregado al carrito: " + libro.getTitulo());
    }

    // Quita un libro por SKU reconectando los enlaces. Costo O(n).
    public boolean eliminarLibro(String sku) {
        NodoCarrito actual = inicio;
        NodoCarrito previo = null;

        while (actual != null) {
            if (actual.libro.getSku().equalsIgnoreCase(sku)) {
                if (previo == null) {
                    inicio = actual.siguiente;
                } else {
                    previo.siguiente = actual.siguiente;
                }
                return true;
            }
            previo = actual;
            actual = actual.siguiente;
        }
        return false;
    }

    // Cuenta cuántas unidades de un SKU ya están reservadas en el carrito.
    public int contarUnidades(String sku) {
        int total = 0;
        NodoCarrito actual = inicio;
        while (actual != null) {
            if (actual.libro.getSku().equalsIgnoreCase(sku)) {
                total++;
            }
            actual = actual.siguiente;
        }
        return total;
    }

    // Devuelve los libros del carrito en un arreglo auxiliar.
    public Libro[] obtenerLibros() {
        int total = 0;
        NodoCarrito actual = inicio;
        while (actual != null) {
            total++;
            actual = actual.siguiente;
        }

        Libro[] libros = new Libro[total];
        actual = inicio;
        int i = 0;
        while (actual != null) {
            libros[i++] = actual.libro;
            actual = actual.siguiente;
        }
        return libros;
    }

    public boolean estaVacio() {
        return inicio == null;
    }

    public void mostrarCarrito() {
        if (inicio == null) {
            System.out.println("El carrito está vacío.");
            return;
        }
        NodoCarrito actual = inicio;
        double total = 0;
        System.out.println("--- CARRITO DE COMPRAS ---");
        while (actual != null) {
            System.out.println("- " + actual.libro.getTitulo() + " | $" + actual.libro.getPrecio());
            total += actual.libro.getPrecio();
            actual = actual.siguiente;
        }
        System.out.println("TOTAL A PAGAR: $" + total);
    }

    // Recorre la lista y suma los precios. Costo O(n).
    public double calcularTotal() {
        double total = 0;
        NodoCarrito actual = inicio;
        while (actual != null) {
            total += actual.libro.getPrecio();
            actual = actual.siguiente;
        }
        return total;
    }

    public void vaciarCarrito() {
        inicio = null;
    }
}
