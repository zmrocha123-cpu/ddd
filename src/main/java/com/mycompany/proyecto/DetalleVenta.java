/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto;

import java.io.Serializable; // Importamos Serializable

/**
 *
 * @author ANGEL ROCHA
 */
public class DetalleVenta implements Serializable { // Implementamos Serializable
    private static final long serialVersionUID = 1L;

    private ProductoBase producto;
    private int cantidad;

    public DetalleVenta(ProductoBase p, int c) {
        producto = p;
        cantidad = c;
    }

    // Getters y Setters requeridos para la manipulación en archivos binarios
    public ProductoBase getProducto() {
        return producto;
    }

    public void setProducto(ProductoBase producto) {
        this.producto = producto;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public double calcularSubtotal() {
        return producto.calcularPrecioFinal() * cantidad;
    }

    public void mostrar() {
        System.out.println("Producto: " + producto.getNombre());
        System.out.println("Cantidad: " + cantidad);
        System.out.println("Subtotal: " + calcularSubtotal());
    }
}

