package com.mycompany.proyecto;

import java.io.Serializable;

/**
 * @author ANGEL ROCHA
 */
public class ProductoProcesado extends ProductoBase implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String descripcion;

    public ProductoProcesado(int codigo, String nombre, double precio, int stock, String d) {
        super(codigo, nombre, precio, stock);
        this.descripcion = d;
    }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    @Override
    public double calcularPrecioFinal() {
        // Accedemos al precio privado usando su método Get
        return getPrecio();
    }

    @Override
    public void mostrar() {
        super.mostrar();
        System.out.println("Descripcion: " + descripcion);
    }
}