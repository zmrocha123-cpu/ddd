/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto;

/**
 *
 * @author ANGEL ROCHA
 */
public class ProductoCultivado extends ProductoBase {
    private String tipoCultivo;

    public ProductoCultivado(int codigo, String nombre, double precio, int stock, String tC) {
        super(codigo, nombre, precio, stock);
        tipoCultivo=tC;
    }

    public double calcularPrecioFinal() {
        return precio;
    }

    public void mostrar() {
        super.mostrar();
        System.out.println("Tipo cultivo: "+tipoCultivo);
    }

}
