package com.ejemplo.model;

/**
 * Representa un producto del catálogo.
 * Clase inmutable: no se exponen setters para garantizar que
 * el catálogo no pueda ser alterado accidentalmente desde las vistas.
 */
public class Producto {
    private final int id;
    private final String nombre;
    private final String categoria;
    private final double precio;
    private final int stock;

    public Producto(int id, String nombre, String categoria,
                    double precio, int stock) {
        this.id = id;
        this.nombre = nombre;
        this.categoria = categoria;
        this.precio = precio;
        this.stock = stock;
    }

    // Getters (sin setters para inmutabilidad del catálogo)
    public int getId()           { return id; }
    public String getNombre()    { return nombre; }
    public String getCategoria() { return categoria; }
    public double getPrecio()    { return precio; }
    public int getStock()        { return stock; }
}
