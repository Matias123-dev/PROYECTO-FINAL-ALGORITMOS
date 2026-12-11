# Librería Virtual E-Commerce

Sistema de consola en Java para gestionar el inventario, el carrito de compras, los pedidos y las operaciones administrativas de una librería. Integra las cuatro unidades del curso de Algoritmos y Estructuras de Datos.

## Integrantes

- Vilca Yana Cielo Esperanza
- Sumario Briceño Matias Francisco
- Oviedo Tapia Matías Samuel

**Curso:** Algoritmos y Estructuras de Datos  
**Ciclo:** 5  
**Docente:** Mtro. Ing. Cesar Cardenas Latorre

## Estructuras utilizadas

| Unidad | Estructura | Uso en el sistema |
|---|---|---|
| 1 | Arreglos y matriz | Catálogo fijo de 9 libros y stock 3x3 |
| 2 | Lista simple | Carrito de compras |
| 2 | Lista doble | Historial de pedidos |
| 3 | Cola FIFO | Pedidos pendientes de atención |
| 3 | Pila LIFO | Deshacer acciones del administrador |
| 4 | Árbol AVL | Búsqueda por título en O(log n) y catálogo ordenado |

## Requisitos

- JDK 11 o superior.
- NetBeans, IntelliJ IDEA o Eclipse (opcional).

## Ejecución desde un IDE

1. Abrir la carpeta `SistemaLibreriaECommerce`.
2. Ejecutar la clase `main.Main` o `sistemalibreriaecommerce.SistemaLibreriaECommerce`.

## Ejecución desde la consola

Ubicado en la carpeta raíz del proyecto:

```bash
javac -encoding UTF-8 -d out -sourcepath src src/main/Main.java
java -cp out main.Main
```

> En Windows, si los acentos se ven extraños en la consola, ejecutar `chcp 65001` antes de `java`.

Para ejecutar las pruebas del árbol AVL:

```bash
javac -encoding UTF-8 -cp out -d out test/PruebasAVL.java
java -cp out PruebasAVL
```

## Credenciales del administrador

- Usuario: `admin`
- Contraseña: `admin123`

## SKUs de ejemplo

- `FIC-001` a `FIC-003`
- `NOF-001` a `NOF-003`
- `JUV-001` a `JUV-003` (`JUV-003` inicia con stock 0)

## Estructura del proyecto

```
src/main/Main.java                 Menú y coordinación general
src/modelos/                       Libro, Pedido y Accion
src/estructuras/                   ListaCarrito, ListaHistorial, ColaPedidos,
                                   PilaAcciones, ArbolAVL y sus nodos
src/servicios/InventarioEstatico   Arreglos y matriz de stock (Unidad 1)
test/PruebasAVL.java               Pruebas de rotaciones, duplicados y escala
```

## Funcionalidades principales

1. Ver el inventario en matriz y el catálogo de libros.
2. Buscar un libro por título con el árbol AVL.
3. Agregar libros al carrito controlando el stock disponible.
4. Quitar libros del carrito y pagar; el pago descuenta el stock.
5. Registrar el pedido en la cola FIFO y en el historial doble.
6. Consultar el historial hacia adelante y hacia atrás.
7. Iniciar sesión como administrador y atender pedidos.
8. Modificar precios y deshacer la última acción (precio o atención).
9. Listar el catálogo ordenado alfabéticamente con el recorrido InOrden.

## Repositorio

Agregar aquí el enlace del repositorio de GitHub o GitLab antes de la entrega:

`https://github.com/usuario/repositorio`
