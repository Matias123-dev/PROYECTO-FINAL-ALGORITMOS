package modelos;

/**
 * Acción administrativa que se guarda en la pila LIFO.
 * Guarda el estado anterior para poder deshacer el cambio.
 */
public class Accion {
    public static final int CAMBIO_PRECIO = 1;
    public static final int ATENDER_PEDIDO = 2;

    private int tipo;
    private String descripcion;
    private String sku;
    private double precioAnterior;
    private Pedido pedido;

    // Acción para deshacer un cambio de precio.
    public Accion(String descripcion, String sku, double precioAnterior) {
        this.tipo = CAMBIO_PRECIO;
        this.descripcion = descripcion;
        this.sku = sku;
        this.precioAnterior = precioAnterior;
        this.pedido = null;
    }

    // Acción para deshacer la atención de un pedido.
    public Accion(String descripcion, Pedido pedido) {
        this.tipo = ATENDER_PEDIDO;
        this.descripcion = descripcion;
        this.pedido = pedido;
        this.sku = null;
        this.precioAnterior = 0;
    }

    public int getTipo() { return tipo; }
    public String getDescripcion() { return descripcion; }
    public String getSku() { return sku; }
    public double getPrecioAnterior() { return precioAnterior; }
    public Pedido getPedido() { return pedido; }
}
