package com.mycompany.proyecto;

import java.io.Serializable;

public abstract class ProductoBase implements Serializable {

    private int codigo;
    private String nombre;
    private double precio;
    private int stock;

    public ProductoBase(int c, String n, double p, int s) {
        codigo=c;
        nombre=n;
        precio=p;
        stock=s;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int c) {
        codigo = c;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String n) {
        nombre = n;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double p) {
        precio = p;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int s) {
        stock = s;
    }

    public void mostrar() {
        System.out.println("Codigo: " + codigo);
        System.out.println("Nombre: " + nombre);
        System.out.println("Precio: " + calcularPrecioFinal());
        System.out.println("Stock: " + stock);
    }

    public void reducirStock(int cantidad) {
        if (cantidad <= stock) {
            stock = stock - cantidad;
        } else {
            System.out.println("Stock insuficiente.");
        }
    }

    public abstract double calcularPrecioFinal();

    public int getUnidadesVendidas() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public void setUnidadesVendidas(int i) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

}

