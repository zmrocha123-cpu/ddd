/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto;

/**
 *
 * @author ANGEL ROCHA
 */
public class ProductoProcesado extends ProductoBase {
    private String descripcion;

    public ProductoProcesado(int codigo, String nombre, double precio, int stock, String d) {
        super(codigo, nombre, precio, stock);
        descripcion=d;
    }

    public double calcularPrecioFinal() {
        return precio;
    }

    public void mostrar() {
        super.mostrar();
        System.out.println("Descripcion: "+descripcion);
    }
}

