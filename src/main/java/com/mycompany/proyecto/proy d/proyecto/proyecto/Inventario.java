/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto;

/**
 *
 * @author ANGEL ROCHA
 */
public class Inventario {
    private ProductoBase[] productos;
    private int cantidadProductos;

    public Inventario() {
        productos=new ProductoBase[20];
        cantidadProductos=0;
    }

    public void agregarProducto(ProductoBase producto) {
        if (cantidadProductos < productos.length) {
            productos[cantidadProductos]=producto;
            cantidadProductos++;
        }
    }

    public ProductoBase buscarProducto(int codigo) {
        for (int i=0;i<cantidadProductos;i++) {
            if (productos[i].getCodigo()==codigo) {
                return productos[i];
            }
        }
        return null;
    }

    public void mostrar() {
        for (int i=0;i<cantidadProductos;i++) {
            productos[i].mostrar();
        }
    }
}


