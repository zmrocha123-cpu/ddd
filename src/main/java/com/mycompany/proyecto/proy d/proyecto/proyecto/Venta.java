/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto;

/**
 *
 * @author ANGEL ROCHA
 */
public class Venta {
    private int numero;
    private String fecha;
    private Cliente cliente;
    private DetalleVenta[] detalles;
    private int cantidad;

    public Venta(int n,String f, Cliente c) {
        numero=n;
        fecha=f;
        cliente=c;
        detalles=new DetalleVenta[10];
        cantidad= 0;
    }

    public void agregarDetalle(DetalleVenta detalle) {
        if (cantidad < detalles.length) {
            detalles[cantidad] = detalle;
            cantidad++;
        }
    }

    public double calcularTotal() {
        double total = 0;
        for (int i = 0; i < cantidad; i++) {
            total = total + detalles[i].calcularSubtotal();
        }
        return total;
    }

    public void mostrarDatos() {
        System.out.println("Numero de venta: "+numero);
        System.out.println("Fecha: "+fecha);
        cliente.mostrar();
        for (int i=0;i<cantidad;i++) {
            detalles[i].mostrar();
        }
        System.out.println("Total: "+calcularTotal());
    }
}


