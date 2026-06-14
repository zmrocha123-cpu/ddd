/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto;

/**
 *
 * @author ANGEL ROCHA
 */
public abstract class ProductoBase {
    protected int codigo;
    protected String nombre;
    protected double precio;
    protected int stock;
    private int unidadesVendidas;

    public ProductoBase(int c, String n,double p, int s) {
        codigo=c;
        nombre=n;
        precio=p;
        stock=s;
        unidadesVendidas=0;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public int getUnidadesVendidas() {
        return unidadesVendidas;
    }

    public void setUnidadesVendidas(int unidadesVendidas) {
        this.unidadesVendidas = unidadesVendidas;
    }

    public void mostrar(){
        System.out.println("Codigo: "+codigo);
        System.out.println("Nombre: "+nombre);
        System.out.println("Precio: "+calcularPrecioFinal());
        System.out.println("Stock: "+stock);
        System.out.println("Total Unidades Vendidas: "+unidadesVendidas);
    }

    public void reducirStock(int cantidad) {
        if (cantidad <= stock) {
            stock = stock - cantidad;
            unidadesVendidas=unidadesVendidas+cantidad;
        }
    }
    public abstract double calcularPrecioFinal();

}
