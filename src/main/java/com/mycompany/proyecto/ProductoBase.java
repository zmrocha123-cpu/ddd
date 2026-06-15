package com.mycompany.proyecto;

import java.io.Serializable;

/**
 * @author ANGEL ROCHA
 */
public abstract class ProductoBase implements Serializable {
    private static final long serialVersionUID = 1L;

    // ATRIBUTOS CORREGIDOS A PRIVATE
    private int codigo;
    private String nombre;
    private double precio;
    private int stock;

    public ProductoBase() {
    }

    public ProductoBase(int c, String n, double p, int s) {
        codigo = c;
        nombre = n;
        precio = p;
        stock = s;
    }

    // Getters y Setters
    public int getCodigo() { return codigo; }
    public void setCodigo(int codigo) { this.codigo = codigo; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }

    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }
    
    public void mostrar() {
        System.out.println("Codigo: " + codigo);
        System.out.println("Nombre: " + nombre);
        System.out.println("Precio: " + calcularPrecioFinal());
        System.out.println("Stock: " + stock);
    }

    public void reducirStock(int cantidad) {
        if (cantidad <= stock) {
            stock = stock - cantidad;
        }
    }

    public abstract double calcularPrecioFinal();
}