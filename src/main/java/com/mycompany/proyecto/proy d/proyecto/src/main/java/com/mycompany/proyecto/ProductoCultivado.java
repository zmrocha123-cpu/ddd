package com.mycompany.proyecto;

import java.io.Serializable;

/**
 * @author ANGEL ROCHA
 */
public class ProductoCultivado extends ProductoBase implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String tipoCultivo;

    public ProductoCultivado(int codigo, String nombre, double precio, int stock, String t) {
        super(codigo, nombre, precio, stock);
        this.tipoCultivo = t;
    }

    public String getTipoCultivo() { return tipoCultivo; }
    public void setTipoCultivo(String tipoCultivo) { this.tipoCultivo = tipoCultivo; }

    @Override
    public double calcularPrecioFinal() {
        // Accedemos al precio privado usando su método Get
        return getPrecio();
    }

    @Override
    public void mostrar() {
        super.mostrar();
        System.out.println("Tipo cultivo: " + tipoCultivo);
    }
}
