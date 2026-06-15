package com.mycompany.proyecto;

import java.io.Serializable;

/**
 * @author ANGEL ROCHA
 */
public class ProductoHorneado extends ProductoBase implements Serializable {
    
    private String fechaHorneado;

    public ProductoHorneado(int codigo, String nombre, double precio, int stock, String f) {
        super(codigo, nombre, precio, stock);
        this.fechaHorneado = f;
    }

    public String getFechaHorneado() { return fechaHorneado; }
    public void setFechaHorneado(String fechaHorneado) { this.fechaHorneado = fechaHorneado; }

    public double calcularPrecioFinal() {
        return getPrecio();
    }
    public void mostrar() {
        super.mostrar();
        System.out.println("Fecha de horneado: "+fechaHorneado);
        
    }
}