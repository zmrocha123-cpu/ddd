package com.mycompany.proyecto;

import java.io.Serializable;

public class Inventario implements Serializable {

    private ProductoBase[] productos;
    private int cantidadProductos;

    public Inventario() {
        productos = new ProductoBase[20];
        cantidadProductos = 0;
    }

    public void agregarProducto(ProductoBase producto) {

    // Verificar si ya existe un producto con el mismo código
    if (buscarProducto(producto.getCodigo()) != null) {
        System.out.println("Error: ya existe un producto con ese código.");
        return;
    }

    // Agregar el producto si hay espacio
    if (cantidadProductos < productos.length) {
        productos[cantidadProductos] = producto;
        cantidadProductos++;
    } else {
        System.out.println("Inventario lleno.");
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
    public double calcularValorInventario() {

    double total = 0;

    for (int i = 0; i < cantidadProductos; i++) {
        total = total + productos[i].getPrecio() * productos[i].getStock();
    }

    return total;
}
}
