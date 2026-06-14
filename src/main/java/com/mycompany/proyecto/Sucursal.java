/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto;

/**
 *
 * @author ANGEL ROCHA
 */
public class Sucursal {
    private String nombre;
    private String direccion;
    private Inventario inventario;
    private Venta[] ventas;
    private int cantidadVentas;

    public Sucursal(String n, String d) {
        nombre=n;
        direccion=d;
        inventario=new Inventario();
        ventas = new Venta[50];
        cantidadVentas = 0;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public Inventario getInventario() {
        return inventario;
    }

    public void setInventario(Inventario inventario) {
        this.inventario = inventario;
    }

    public Venta[] getVentas() {
        return ventas;
    }

    public void setVentas(Venta[] ventas) {
        this.ventas = ventas;
    }

    public int getCantidadVentas() {
        return cantidadVentas;
    }

    public void setCantidadVentas(int cantidadVentas) {
        this.cantidadVentas = cantidadVentas;
    }
    public void registrarVenta(Venta v) {
        if (cantidadVentas < ventas.length) {
        ventas[cantidadVentas] = v;
        cantidadVentas++;}
    }
    public void compararVenta(Sucursal b) {
        if (cantidadVentas>b.getCantidadVentas()) {
            System.out.println(nombre +"tiene mas ventas");
        } else if (cantidadVentas<b.getCantidadVentas()) {
            System.out.println(b.getNombre()+"tiene mas ventas");
        } else {
            System.out.println("Ambas tienen misma cantidad de ventas");
        }
    }

    public void mostrar() {
        System.out.println("Sucursal: "+nombre);
        System.out.println("Direccion: "+direccion);
    }
}

