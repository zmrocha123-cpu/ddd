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
        if (cliente!=null) {
            cliente.incrementarV();
        }
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public DetalleVenta[] getDetalles() {
        return detalles;
    }

    public void setDetalles(DetalleVenta[] detalles) {
        this.detalles = detalles;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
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

    public void mostrar() {
        System.out.println("Numero de venta: "+numero);
        System.out.println("Fecha: "+fecha);
        cliente.mostrar();
        for (int i=0;i<cantidad;i++) {
            detalles[i].mostrar();
        }
        System.out.println("Total: "+calcularTotal());
    }
}


