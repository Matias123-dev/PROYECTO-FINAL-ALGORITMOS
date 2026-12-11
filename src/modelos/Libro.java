package modelos;

/**
 * Representa un libro del catálogo de la librería.
 * Guarda los datos que se muestran al cliente y el stock disponible.
 */
public class Libro {
    private String sku;
    private String titulo;
    private double precio;
    private String categoria;
    private int stock;

    public Libro(String sku, String titulo, double precio, String categoria, int stock) {
        this.sku = sku;
        this.titulo = titulo;
        this.precio = precio;
        this.categoria = categoria;
        this.stock = stock;
    }

    public String getSku() { return sku; }
    public String getTitulo() { return titulo; }
    public double getPrecio() { return precio; }
    public String getCategoria() { return categoria; }
    public int getStock() { return stock; }

    public void setPrecio(double precio) { this.precio = precio; }
    public void setStock(int stock) { this.stock = stock; }

    @Override
    public String toString() {
        return "SKU: " + sku + " | Título: " + titulo + " | Precio: $" + precio
                + " | Categoría: " + categoria + " | Stock: " + stock;
    }
}
