# 🍽️ Restaurante Don Juanco

Sistema de punto de venta por consola para el Restaurante Don Juanco, desarrollado en Java. Permite gestionar pedidos por categoría, generar facturas con IVA y consultar un reporte básico de ventas del día desde un panel de administrador.

---

## ▶️ Cómo ejecutar

**Requisitos:** Java 14 o superior (se usan switch expressions con `->`).

```bash
# Compilar
javac App.java

# Ejecutar
java App
```

---

## 🧭 Funcionalidades

### Cliente
- Navegar el menú por categorías: Entradas, Platos Fuertes, Bebidas y Postres.
- Agregar productos al pedido (valida stock disponible).
- Ver resumen del pedido antes de pagar.
- Facturar con desglose de subtotal, IVA (19%) y total.

### Administrador
- Acceso protegido por clave (`admin123`).
- Ver todos los productos con precio y stock actual.
- Surtir stock de cualquier producto.
- Cambiar el precio de cualquier producto.
- Consultar reporte del día: clientes atendidos y ventas totales.

---

## 📁 Estructura del código

```
App.java
│
├── main()              → Carga de productos y menú principal
├── menuCliente()       → Flujo de pedido del cliente
├── agregarProducto()   → Muestra categoría y añade al pedido
├── verPedido()         → Resumen del pedido actual
├── facturar()          → Genera factura con IVA y acumula ventas
│
├── menuAdmin()         → Autenticación y panel admin
├── verProductos()      → Lista todos los productos
├── surtirStock()       → Aumenta stock de un producto
├── cambiarPrecio()     → Modifica precio de un producto
└── reporteVentas()     → Muestra ventas y clientes del día
```

---

## 🗂️ Estructura de datos

Los productos se almacenan en **cuatro ArrayLists paralelos**, siguiendo el mismo patrón de una máquina expendedora:

| ArrayList     | Tipo      | Contenido               |
|---------------|-----------|-------------------------|
| `nombres`     | `String`  | Nombre del producto     |
| `precios`     | `Double`  | Precio unitario         |
| `stock`       | `Integer` | Unidades disponibles    |
| `categorias`  | `String`  | Entrada / Plato Fuerte / Bebida / Postre |

El pedido activo se maneja con otros dos ArrayLists paralelos (`pedidoNombres`, `pedidoPrecios`) que se limpian al facturar o al volver al menú principal.

---

## 📌 Notas

- Todos los precios están en pesos colombianos (COP).
- El IVA aplicado es del 19%, incluido en el total de la factura.
- La clave de administrador por defecto es `admin123`.