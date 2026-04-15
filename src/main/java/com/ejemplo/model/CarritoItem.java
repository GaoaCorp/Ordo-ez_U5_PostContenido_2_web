package com.ejemplo.model;

/**
 * Representa una línea del carrito: un producto y la cantidad comprada.
 * La cantidad es mutable porque se actualiza al agregar más unidades.
 */
public class CarritoItem {
    private final Producto producto;
    private int cantidad;

    public CarritoItem(Producto producto, int cantidad) {
        this.producto = producto;
        this.cantidad = cantidad;
    }

    public Producto getProducto() { return producto; }
    public int getCantidad()      { return cantidad; }
    public void setCantidad(int cantidad) { this.cantidad = cantidad; }

    /** Calcula el subtotal (precio unitario * cantidad). Usado por JSP/EL. */
    public double getSubtotal() {
        return producto.getPrecio() * cantidad;
    }
}
