package main;

import estructuras.ArbolAVL;
import estructuras.ColaPedidos;
import estructuras.ListaCarrito;
import estructuras.ListaHistorial;
import estructuras.PilaAcciones;
import java.util.Scanner;
import modelos.Accion;
import modelos.Libro;
import modelos.Pedido;
import servicios.InventarioEstatico;

/**
 * Menú principal del sistema Librería Virtual E-Commerce.
 * Coordina las estructuras de las cuatro unidades del curso.
 */
public class Main {
    private static final String ADMIN_USUARIO = "admin";
    private static final String ADMIN_CLAVE = "admin123";

    public static void main(String[] args) {
        InventarioEstatico inventario = new InventarioEstatico();
        ListaCarrito carrito = new ListaCarrito();
        ListaHistorial historial = new ListaHistorial();
        ColaPedidos colaPedidos = new ColaPedidos();
        PilaAcciones pilaAdmin = new PilaAcciones();
        ArbolAVL arbolCatalogo = cargarArbol(inventario);

        Scanner sc = new Scanner(System.in);
        boolean continuar = true;
        int contadorPedidos = 1;

        while (continuar) {
            System.out.println("\n=== LIBRERÍA VIRTUAL E-COMMERCE ===");
            System.out.println("1. Ver Catálogo e Inventario (Unidad 1)");
            System.out.println("2. Buscar Libro por Título (Árbol AVL - Unidad 4)");
            System.out.println("3. Agregar al Carrito (Lista Simple - Unidad 2)");
            System.out.println("4. Ver Carrito, Quitar o Pagar");
            System.out.println("5. Ver Historial de Compras (Lista Doble - Unidad 2)");
            System.out.println("6. Modo Administrador (Cola/Pila - Unidad 3)");
            System.out.println("7. Ver Catálogo Ordenado (Recorrido InOrden - Unidad 4)");
            System.out.println("8. Salir");
            System.out.print("Seleccione una opción: ");

            int opcion = leerEntero(sc);
            if (opcion == -1) {
                continue;
            }

            switch (opcion) {
                case 1:
                    inventario.mostrarMatriz();
                    inventario.mostrarLibros();
                    break;

                case 2:
                    System.out.print("Ingrese el título del libro a buscar: ");
                    String tituloBuscar = sc.nextLine().trim();
                    Libro encontrado = arbolCatalogo.buscar(tituloBuscar);
                    if (encontrado != null) {
                        System.out.println("¡Libro encontrado en O(log n)! -> " + encontrado);
                    } else {
                        System.out.println("Libro no encontrado en el catálogo.");
                    }
                    break;

                case 3:
                    System.out.print("Ingrese el SKU del libro (Ej. FIC-001): ");
                    String sku = sc.nextLine().trim();
                    Libro libro = inventario.obtenerLibroPorSKU(sku);
                    if (libro == null) {
                        System.out.println("SKU no válido.");
                    } else {
                        int reservados = carrito.contarUnidades(libro.getSku());
                        int disponibles = libro.getStock() - reservados;
                        if (disponibles > 0) {
                            carrito.agregarLibro(libro);
                        } else {
                            System.out.println("No hay stock disponible de este libro.");
                        }
                    }
                    break;

                case 4:
                    menuCarrito(sc, inventario, carrito, historial, colaPedidos, contadorPedidos);
                    contadorPedidos = contarPedidos(historial);
                    arbolCatalogo = cargarArbol(inventario);
                    break;

                case 5:
                    if (historial.estaVacio()) {
                        System.out.println("No hay compras registradas.");
                    } else {
                        System.out.println("1. Recorrer hacia adelante");
                        System.out.println("2. Recorrer hacia atrás");
                        System.out.print("Opción: ");
                        String direccion = sc.nextLine().trim();
                        if (direccion.equals("1")) {
                            historial.mostrarHistorialAdelante();
                        } else if (direccion.equals("2")) {
                            historial.mostrarHistorialAtras();
                        } else {
                            System.out.println("Opción no válida.");
                        }
                    }
                    break;

                case 6:
                    System.out.print("Usuario: ");
                    String usuario = sc.nextLine().trim();
                    System.out.print("Contraseña: ");
                    String clave = sc.nextLine().trim();
                    if (usuario.equals(ADMIN_USUARIO) && clave.equals(ADMIN_CLAVE)) {
                        menuAdmin(sc, inventario, colaPedidos, pilaAdmin, arbolCatalogo);
                    } else {
                        System.out.println("Credenciales incorrectas. Acceso denegado.");
                    }
                    break;

                case 7:
                    arbolCatalogo.mostrarCatalogo();
                    break;

                case 8:
                    continuar = false;
                    System.out.println("Saliendo del sistema...");
                    break;

                default:
                    System.out.println("Opción no válida.");
            }
        }
        sc.close();
    }

    // Carga el catálogo actual del inventario en un árbol AVL.
    private static ArbolAVL cargarArbol(InventarioEstatico inventario) {
        ArbolAVL arbol = new ArbolAVL();
        for (String sku : inventario.getSkus()) {
            if (sku != null) {
                arbol.insertar(inventario.obtenerLibroPorSKU(sku));
            }
        }
        return arbol;
    }

    // Lee un entero controlando entradas inválidas.
    private static int leerEntero(Scanner sc) {
        try {
            return Integer.parseInt(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Error: ingrese un número válido.");
            return -1;
        }
    }

    // Calcula el siguiente número de pedido a partir del historial.
    private static int contarPedidos(ListaHistorial historial) {
        return historial.contarPedidos() + 1;
    }

    // Submenú del carrito: pagar, quitar un libro o volver.
    private static void menuCarrito(Scanner sc, InventarioEstatico inventario,
            ListaCarrito carrito, ListaHistorial historial,
            ColaPedidos colaPedidos, int contadorPedidos) {
        if (carrito.estaVacio()) {
            System.out.println("El carrito está vacío.");
            return;
        }

        carrito.mostrarCarrito();
        System.out.println("1. Pagar");
        System.out.println("2. Quitar un libro");
        System.out.println("3. Volver");
        System.out.print("Opción: ");
        int accion = leerEntero(sc);

        if (accion == 2) {
            System.out.print("Ingrese el SKU del libro a quitar: ");
            String skuQuitar = sc.nextLine().trim();
            if (carrito.eliminarLibro(skuQuitar)) {
                System.out.println("Libro quitado del carrito.");
            } else {
                System.out.println("Ese libro no está en el carrito.");
            }
            return;
        }

        if (accion != 1) {
            return;
        }

        System.out.print("¿Desea proceder con el pago? (S/N): ");
        String respuesta = sc.nextLine().trim();
        if (!respuesta.equalsIgnoreCase("S")) {
            System.out.println("Pago cancelado.");
            return;
        }

        // Verifica que el stock alcance para todas las unidades del carrito.
        Libro[] libros = carrito.obtenerLibros();
        for (Libro libro : libros) {
            int unidades = carrito.contarUnidades(libro.getSku());
            if (inventario.obtenerStock(libro.getSku()) < unidades) {
                System.out.println("No hay stock suficiente de " + libro.getTitulo() + ".");
                return;
            }
        }

        // Descuenta una unidad por cada libro y genera el pedido.
        for (Libro libro : libros) {
            inventario.descontarStock(libro.getSku(), 1);
        }

        String codigo = "PED-" + String.format("%03d", contadorPedidos);
        Pedido nuevoPedido = new Pedido(codigo, "Cliente Web", carrito.calcularTotal());
        colaPedidos.encolar(nuevoPedido);
        historial.registrarPedido(nuevoPedido);
        carrito.vaciarCarrito();
        System.out.println("Pago exitoso. Pedido " + codigo + " generado y en cola.");
    }

    // Panel del administrador: cola FIFO, cambio de precio y deshacer (pila LIFO).
    private static void menuAdmin(Scanner sc, InventarioEstatico inventario,
            ColaPedidos cola, PilaAcciones pila, ArbolAVL arbol) {
        boolean salir = false;

        while (!salir) {
            System.out.println("\n--- PANEL DE ADMINISTRADOR ---");
            System.out.println("1. Ver Cola de Pedidos Pendientes (FIFO)");
            System.out.println("2. Atender siguiente Pedido");
            System.out.println("3. Modificar Precio de un Libro");
            System.out.println("4. Deshacer última acción (LIFO)");
            System.out.println("5. Volver al menú principal");
            System.out.print("Opción: ");
            String opcion = sc.nextLine().trim();

            switch (opcion) {
                case "1":
                    cola.mostrarCola();
                    break;

                case "2":
                    Pedido atendido = cola.desencolar();
                    if (atendido != null) {
                        System.out.println("Pedido atendido y empacado: " + atendido.getCodigoOrden());
                        pila.apilar(new Accion("Atender pedido " + atendido.getCodigoOrden(), atendido));
                    } else {
                        System.out.println("No hay pedidos en cola.");
                    }
                    break;

                case "3":
                    System.out.print("Ingrese SKU del libro a modificar: ");
                    String skuMod = sc.nextLine().trim();
                    Libro libroMod = inventario.obtenerLibroPorSKU(skuMod);
                    if (libroMod == null) {
                        System.out.println("SKU no válido.");
                        break;
                    }
                    System.out.print("Ingrese nuevo precio: ");
                    try {
                        double nuevoPrecio = Double.parseDouble(sc.nextLine().trim());
                        if (nuevoPrecio <= 0) {
                            System.out.println("El precio debe ser mayor que cero.");
                            break;
                        }
                        double precioAnterior = libroMod.getPrecio();
                        inventario.actualizarPrecio(libroMod.getSku(), nuevoPrecio);
                        arbol.actualizarDatos(libroMod.getSku(), nuevoPrecio, libroMod.getStock());
                        pila.apilar(new Accion("Cambio de precio de " + libroMod.getSku()
                                + " de $" + precioAnterior + " a $" + nuevoPrecio,
                                libroMod.getSku(), precioAnterior));
                        System.out.println("Precio actualizado correctamente.");
                    } catch (NumberFormatException e) {
                        System.out.println("Precio inválido.");
                    }
                    break;

                case "4":
                    Accion ultima = pila.desapilar();
                    if (ultima == null) {
                        System.out.println("No hay acciones para deshacer.");
                        break;
                    }
                    if (ultima.getTipo() == Accion.CAMBIO_PRECIO) {
                        inventario.actualizarPrecio(ultima.getSku(), ultima.getPrecioAnterior());
                        arbol.actualizarDatos(ultima.getSku(),
                                ultima.getPrecioAnterior(), inventario.obtenerStock(ultima.getSku()));
                        System.out.println("Deshaciendo: " + ultima.getDescripcion());
                        System.out.println("Precio restaurado a $" + ultima.getPrecioAnterior() + ".");
                    } else if (ultima.getTipo() == Accion.ATENDER_PEDIDO) {
                        cola.encolarAlFrente(ultima.getPedido());
                        System.out.println("Deshaciendo: " + ultima.getDescripcion());
                        System.out.println("Pedido " + ultima.getPedido().getCodigoOrden()
                                + " devuelto al frente de la cola.");
                    }
                    break;

                case "5":
                    salir = true;
                    break;

                default:
                    System.out.println("Opción inválida.");
            }
        }
    }
}
