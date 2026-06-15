/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto;

/**
 *
 * @author ANGEL ROCHA
 */
public class ProductoHorneado extends ProductoBase {
    private String fechaHorneado;

    public ProductoHorneado(int codigo, String nombre, double precio, int stock, String tH) {
        super(codigo, nombre, precio, stock);
        fechaHorneado=tH;
    }

    public double calcularPrecioFinal() {
        return precio;
    }

    public void mostrar() {
        super.mostrar();
        System.out.println("Fecha de horneado: "+fechaHorneado);
    }
}
