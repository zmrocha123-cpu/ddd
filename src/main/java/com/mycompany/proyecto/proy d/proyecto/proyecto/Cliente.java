/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto;

/**
 *
 * @author ANGEL ROCHA
 */
public class Cliente {
    private String nombre;
    private String telefono;

    public Cliente(String n,String t) {
        nombre=n;
        telefono=t;
    }

    public String getNombre() {
        return nombre;
    }

    public void mostrar() {
        System.out.println("Cliente: "+nombre);
        System.out.println("Telefono: "+telefono);
    }
}


