package com.mycompany.proyecto;

import java.io.Serializable;

/**
 * @author ANGEL ROCHA
 */
public class ProductoHorneado extends ProductoBase implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String fechaHorneado;

    public ProductoHorneado(int codigo, String nombre, double precio, int stock, String f) {
        super(codigo, nombre, precio, stock);
        this.fechaHorneado = f;
    }

    public String getFechaHorneado() { return fechaHorneado; }
    public void setFechaHorneado(String fechaHorneado) { this.fechaHorneado = fechaHorneado; }

    @Override
    public double calcularPrecioFinal() {
        // Accedemos al precio privado usando su método Get
        return getPrecio();
    }

    @Override
    public void mostrar() {
        super.mostrar();
        System.out.println("Fecha de horneado: " + fechaHorneado);
    }
}