/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto;

import java.io.Serializable; // 1. IMPORTAMOS LA INTERFAZ SERIALIZABLE

/**
 *
 * @author ANGEL ROCHA
 */
public class Inventario implements Serializable { // 2. IMPLEMENTAMOS SERIALIZABLE
    // Atributo recomendado para el control de versiones de objetos serializables
    private static final long serialVersionUID = 1L;

    private ProductoBase[] productos;
    private int cantidadProductos;

    public Inventario() {
        productos = new ProductoBase[20];
        cantidadProductos = 0;
    }

    // Getters y Setters (Es una buena práctica añadirlos para el manejo dinámico de archivos)
    public ProductoBase[] getProductos() {
        return productos;
    }

    public void setProductos(ProductoBase[] productos) {
        this.productos = productos;
    }

    public int getCantidadProductos() {
        return cantidadProductos;
    }

    public void setCantidadProductos(int cantidadProductos) {
        this.cantidadProductos = cantidadProductos;
    }

    public void agregarProducto(ProductoBase producto) {
        if (cantidadProductos < productos.length) {
            productos[cantidadProductos] = producto;
            cantidadProductos++;
        }
    }

    public ProductoBase buscarProducto(int codigo) {
        for (int i = 0; i < cantidadProductos; i++) {
            if (productos[i].getCodigo() == codigo) {
                return productos[i];
            }
        }
        return null;
    }

    public void mostrar() {
        for (int i = 0; i < cantidadProductos; i++) {
            productos[i].mostrar();
        }
    }
}