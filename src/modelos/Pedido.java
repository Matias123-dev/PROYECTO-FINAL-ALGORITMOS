package modelos;

/**
 * Representa un pedido generado después del pago.
 * Se guarda en la cola FIFO y en el historial de compras.
 */
public class Pedido {
    private String codigoOrden;
    private String cliente;
    private double total;

    public Pedido(String codigoOrden, String cliente, double total) {
        this.codigoOrden = codigoOrden;
        this.cliente = cliente;
        this.total = total;
    }

    public String getCodigoOrden() { return codigoOrden; }
    public String getCliente() { return cliente; }
    public double getTotal() { return total; }

    @Override
    public String toString() {
        return "Orden: " + codigoOrden + " | Cliente: " + cliente + " | Total: $" + total;
    }
}
