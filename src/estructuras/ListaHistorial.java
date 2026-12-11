package estructuras;

import modelos.Pedido;

/**
 * Lista doblemente enlazada del historial de compras (Unidad 2).
 * Guarda punteros al inicio y al fin para registrar pedidos en O(1).
 */
public class ListaHistorial {
    private NodoHistorial inicio;
    private NodoHistorial fin;

    public ListaHistorial() {
        this.inicio = null;
        this.fin = null;
    }

    // Registra un pedido al final usando el puntero fin. Costo O(1).
    public void registrarPedido(Pedido pedido) {
        NodoHistorial nuevo = new NodoHistorial(pedido);
        if (inicio == null) {
            inicio = fin = nuevo;
        } else {
            fin.siguiente = nuevo;
            nuevo.anterior = fin;
            fin = nuevo;
        }
    }

    public boolean estaVacio() {
        return inicio == null;
    }

    // Cuenta los pedidos registrados en el historial.
    public int contarPedidos() {
        int total = 0;
        NodoHistorial actual = inicio;
        while (actual != null) {
            total++;
            actual = actual.siguiente;
        }
        return total;
    }

    // Recorrido desde el primer pedido hasta el último.
    public void mostrarHistorialAdelante() {
        if (inicio == null) {
            System.out.println("No hay compras registradas.");
            return;
        }
        NodoHistorial actual = inicio;
        System.out.println("--- HISTORIAL DE COMPRAS (Hacia adelante) ---");
        while (actual != null) {
            System.out.println(actual.pedido.toString());
            actual = actual.siguiente;
        }
    }

    // Recorrido desde el último pedido hasta el primero.
    public void mostrarHistorialAtras() {
        if (fin == null) {
            System.out.println("No hay compras registradas.");
            return;
        }
        NodoHistorial actual = fin;
        System.out.println("--- HISTORIAL DE COMPRAS (Hacia atrás) ---");
        while (actual != null) {
            System.out.println(actual.pedido.toString());
            actual = actual.anterior;
        }
    }
}
