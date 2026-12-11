package servicios;

import modelos.Libro;

/**
 * Inventario base de la librería con estructuras estáticas (Unidad 1):
 * un arreglo de categorías, arreglos paralelos de libros y una matriz 3x3 de stock.
 */
public class InventarioEstatico {
    private String[] categorias = {"Ficción", "No Ficción", "Novela Juvenil"};
    private String[] skus = new String[9];
    private String[] titulos = new String[9];
    private double[] precios = new double[9];
    private int[][] matrizStock = new int[3][3];

    public InventarioEstatico() {
        cargarDatosIniciales();
    }

    // Carga los 9 libros del fondo fijo (3 por categoría).
    private void cargarDatosIniciales() {
        skus[0] = "FIC-001"; titulos[0] = "Cien Años de Soledad";      precios[0] = 25.50; matrizStock[0][0] = 10;
        skus[1] = "FIC-002"; titulos[1] = "1984";                      precios[1] = 18.00; matrizStock[0][1] = 15;
        skus[2] = "FIC-003"; titulos[2] = "El Gran Gatsby";            precios[2] = 20.00; matrizStock[0][2] = 8;

        skus[3] = "NOF-001"; titulos[3] = "Sapiens";                   precios[3] = 30.00; matrizStock[1][0] = 12;
        skus[4] = "NOF-002"; titulos[4] = "El Gen Egoísta";            precios[4] = 22.50; matrizStock[1][1] = 5;
        skus[5] = "NOF-003"; titulos[5] = "Breve Historia del Tiempo"; precios[5] = 28.00; matrizStock[1][2] = 7;

        skus[6] = "JUV-001"; titulos[6] = "Harry Potter";              precios[6] = 19.99; matrizStock[2][0] = 20;
        skus[7] = "JUV-002"; titulos[7] = "Los Juegos del Hambre";     precios[7] = 17.50; matrizStock[2][1] = 18;
        skus[8] = "JUV-003"; titulos[8] = "Percy Jackson";             precios[8] = 15.00; matrizStock[2][2] = 0;
    }

    // Muestra la matriz de stock: filas = categorías, columnas = libros.
    public void mostrarMatriz() {
        System.out.println("\n--- INVENTARIO EN MATRIZ (Categorías vs Libros) ---");
        System.out.printf("%-16s %-10s %-10s %-10s%n", "Categoría", "Libro 1", "Libro 2", "Libro 3");
        for (int i = 0; i < 3; i++) {
            System.out.printf("%-16s ", categorias[i]);
            for (int j = 0; j < 3; j++) {
                System.out.printf("| %-6d ", matrizStock[i][j]);
            }
            System.out.println("|");
        }
    }

    // Lista los datos de los 9 libros del fondo fijo.
    public void mostrarLibros() {
        System.out.println("\n--- LIBROS DEL CATÁLOGO ---");
        for (int i = 0; i < skus.length; i++) {
            int fila = i / 3;
            int columna = i % 3;
            System.out.println(skus[i] + " | " + titulos[i] + " | $" + precios[i]
                    + " | " + categorias[fila] + " | Stock: " + matrizStock[fila][columna]);
        }
    }

    // Busca un libro por SKU y devuelve una copia con el stock actual.
    public Libro obtenerLibroPorSKU(String sku) {
        int indice = buscarIndice(sku);
        if (indice == -1) {
            return null;
        }
        int fila = indice / 3;
        int columna = indice % 3;
        return new Libro(skus[indice], titulos[indice], precios[indice],
                categorias[fila], matrizStock[fila][columna]);
    }

    // Descuenta unidades de la matriz si hay stock suficiente.
    public boolean descontarStock(String sku, int cantidad) {
        int indice = buscarIndice(sku);
        if (indice == -1) {
            return false;
        }
        int fila = indice / 3;
        int columna = indice % 3;
        if (matrizStock[fila][columna] < cantidad) {
            return false;
        }
        matrizStock[fila][columna] -= cantidad;
        return true;
    }

    public void actualizarStock(String sku, int nuevoStock) {
        int indice = buscarIndice(sku);
        if (indice != -1) {
            matrizStock[indice / 3][indice % 3] = nuevoStock;
        }
    }

    public void actualizarPrecio(String sku, double nuevoPrecio) {
        int indice = buscarIndice(sku);
        if (indice != -1) {
            precios[indice] = nuevoPrecio;
        }
    }

    public int obtenerStock(String sku) {
        int indice = buscarIndice(sku);
        return indice == -1 ? -1 : matrizStock[indice / 3][indice % 3];
    }

    // Devuelve la posición del SKU dentro de los arreglos paralelos.
    private int buscarIndice(String sku) {
        for (int i = 0; i < skus.length; i++) {
            if (skus[i] != null && skus[i].equalsIgnoreCase(sku)) {
                return i;
            }
        }
        return -1;
    }

    public String[] getCategorias() { return categorias; }
    public String[] getSkus() { return skus; }
    public String[] getTitulos() { return titulos; }
    public double[] getPrecios() { return precios; }
    public int[][] getMatrizStock() { return matrizStock; }
}
