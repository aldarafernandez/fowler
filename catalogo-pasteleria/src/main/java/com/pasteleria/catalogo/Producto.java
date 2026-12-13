package com.pasteleria.catalogo;

public class Producto {

    private Long id;
    private String nombre;
    private double precio;
    private Categoria categoria;
    private String imagen;
    private String descripcion;

    public Producto() {
    }

    public Producto(Long id, String nombre, double precio, Categoria categoria, String descripcion, String imagen) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.categoria = categoria;
        this.imagen = imagen;
        this.descripcion = descripcion;
    }

    public Long getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getImagen() {
        return imagen;
    }
}