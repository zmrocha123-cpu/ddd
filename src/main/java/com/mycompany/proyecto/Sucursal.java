package com.mycompany.proyecto;

import java.io.Serializable;

/**
 * @author ANGEL ROCHA
 */
public class Sucursal implements Serializable {
    private static final long serialVersionUID = 1L;

    private String nombre;
    private String direccion;
    private Inventario inventario;

    public Sucursal(String n, String d) {
        nombre = n;
        direccion = d;
        inventario = new Inventario();
    }

    // Getters y Setters requeridos para la manipulación en archivos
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

    public void mostrar() {
        System.out.println("Sucursal: " + nombre);
        System.out.println("Direccion: " + direccion);
    }

    public void registrarVenta(Venta ventaChiqui) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public int getCantidadVentas() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    void compararVenta(Sucursal bioMarket) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

}