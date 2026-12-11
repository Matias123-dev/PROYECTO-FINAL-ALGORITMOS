import estructuras.ArbolAVL;
import modelos.Libro;

/**
 * Pruebas básicas del árbol AVL: rotaciones, duplicados y escalabilidad.
 * Se ejecuta desde la carpeta raíz del proyecto:
 *   javac -encoding UTF-8 -cp out -d out test/PruebasAVL.java
 *   java -cp out PruebasAVL
 */
public class PruebasAVL {

    public static void main(String[] args) {
        System.out.println("=== PRUEBAS DEL ÁRBOL AVL ===");

        // CP-17: inserciones ascendentes A..G (rotaciones simples LL y RR).
        ArbolAVL avl1 = new ArbolAVL();
        for (String titulo : new String[]{"A", "B", "C", "D", "E", "F", "G"}) {
            avl1.insertar(new Libro("T-" + titulo, titulo, 10, "Prueba", 1));
        }
        System.out.println("CP-17 Altura: " + avl1.getAltura() + " (esperado 3)");
        System.out.println("CP-17 Rotaciones: " + avl1.getRotaciones() + " (esperado 4)");

        // CP-18: rotación doble LR.
        ArbolAVL avlLR = new ArbolAVL();
        for (String titulo : new String[]{"C", "A", "B"}) {
            avlLR.insertar(new Libro("LR-" + titulo, titulo, 10, "Prueba", 1));
        }
        System.out.println("CP-18 LR raíz: " + avlLR.getTituloRaiz()
                + " | rotaciones: " + avlLR.getRotaciones() + " (esperado B / 2)");

        // CP-18: rotación doble RL.
        ArbolAVL avlRL = new ArbolAVL();
        for (String titulo : new String[]{"A", "C", "B"}) {
            avlRL.insertar(new Libro("RL-" + titulo, titulo, 10, "Prueba", 1));
        }
        System.out.println("CP-18 RL raíz: " + avlRL.getTituloRaiz()
                + " | rotaciones: " + avlRL.getRotaciones() + " (esperado B / 2)");

        // CP-19: catálogo real de 9 libros.
        ArbolAVL catalogo = new ArbolAVL();
        String[] titulos = {
            "Cien Años de Soledad", "1984", "El Gran Gatsby",
            "Sapiens", "El Gen Egoísta", "Breve Historia del Tiempo",
            "Harry Potter", "Los Juegos del Hambre", "Percy Jackson"
        };
        for (int i = 0; i < titulos.length; i++) {
            catalogo.insertar(new Libro("LIB-" + (i + 1), titulos[i], 20, "Prueba", 5));
        }
        System.out.println("CP-19 Catálogo: altura " + catalogo.getAltura()
                + " | rotaciones " + catalogo.getRotaciones()
                + " | nodos " + catalogo.getCantidad() + " (esperado altura 4)");

        // CP-20: un título duplicado no debe cambiar el árbol.
        int antes = catalogo.getCantidad();
        catalogo.insertar(new Libro("DUP-001", "1984", 20, "Prueba", 5));
        System.out.println("CP-20 Duplicado: nodos " + antes + " -> " + catalogo.getCantidad()
                + " (sin cambios)");

        // CP-21: 1000 títulos en orden ascendente; el AVL debe mantenerse bajo.
        ArbolAVL grande = new ArbolAVL();
        for (int i = 1; i <= 1000; i++) {
            String titulo = String.format("Libro %04d", i);
            grande.insertar(new Libro("G-" + i, titulo, 10, "Prueba", 1));
        }
        System.out.println("CP-21 1000 títulos: altura " + grande.getAltura()
                + " (esperado <= 14) | rotaciones " + grande.getRotaciones());
    }
}
