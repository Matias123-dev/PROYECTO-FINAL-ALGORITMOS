package estructuras;

import modelos.Pedido;

/**
 * Cola FIFO de pedidos (Unidad 3).
 * El primer pedido que llega es el primero en atenderse.
 */
public class ColaPedidos {
    private NodoPedido frente;
    private NodoPedido fin;

    private class NodoPedido {
        Pedido pedido;
        NodoPedido siguiente;

        NodoPedido(Pedido pedido) {
            this.pedido = pedido;
            this.siguiente = null;
        }
    }

    public ColaPedidos() {
        this.frente = null;
        this.fin = null;
    }

    // Agrega un pedido al final de la cola. Costo O(1).
    public void encolar(Pedido pedido) {
        NodoPedido nuevo = new NodoPedido(pedido);
        if (fin == null) {
            frente = fin = nuevo;
        } else {
            fin.siguiente = nuevo;
            fin = nuevo;
        }
        System.out.println("Pedido en cola de preparación: " + pedido.getCodigoOrden());
    }

    // Reinserta un pedido al frente; se usa al deshacer una atención.
    public void encolarAlFrente(Pedido pedido) {
        NodoPedido nuevo = new NodoPedido(pedido);
        if (frente == null) {
            frente = fin = nuevo;
        } else {
            nuevo.siguiente = frente;
            frente = nuevo;
        }
    }

    // Retira y devuelve el pedido más antiguo. Costo O(1).
    public Pedido desencolar() {
        if (frente == null) {
            return null;
        }
        Pedido pedido = frente.pedido;
        frente = frente.siguiente;
        if (frente == null) {
            fin = null;
        }
        return pedido;
    }

    public boolean estaVacia() {
        return frente == null;
    }

    public void mostrarCola() {
        if (frente == null) {
            System.out.println("No hay pedidos en espera.");
            return;
        }
        NodoPedido actual = frente;
        System.out.println("--- COLA DE PEDIDOS PENDIENTES (FIFO) ---");
        while (actual != null) {
            System.out.println(actual.pedido.toString());
            actual = actual.siguiente;
        }
    }
}
