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

    public Sucursal(String n, String d) {
        nombre=n;
        direccion=d;
        inventario=new Inventario();
    }

    public Inventario getInventario() {
        return inventario;
    }

    public void mostrar() {
        System.out.println("Sucursal: "+nombre);
        System.out.println("Direccion: "+direccion);
    }
}

