package com.mycompany.proyecto;

import java.io.*;

public class ArchVenta {

    private String nomArch;

    public ArchVenta(String n) {
        nomArch = n;
    }

    // Crear el archivo
    public void crear() {
        try {
            File archivo = new File(nomArch);

            if (!archivo.exists()) {
                ObjectOutputStream out =
                        new ObjectOutputStream(new FileOutputStream(nomArch));
                out.close();
                System.out.println("Archivo creado.");
            } else {
                System.out.println("El archivo ya existe.");
            }

        } catch (IOException e) {
            System.out.println("Error al crear el archivo.");
        }
    }

    // Adicionar una venta
    public void adicionar(Venta v) {

        try {
            ObjectOutputStream out;

            File archivo = new File(nomArch);

            if (archivo.length() == 0) {
                out = new ObjectOutputStream(
                        new FileOutputStream(nomArch, true));
            } else {
                out = new AddObjectOutputStream(
                        new FileOutputStream(nomArch, true));
            }

            out.writeObject(v);
            out.close();

            System.out.println("Venta guardada correctamente.");

        } catch (IOException e) {
            System.out.println("Error al guardar la venta.");
        }
    }

    // Listar todas las ventas
    public void listar() {

        try {
            ObjectInputStream in =
                    new ObjectInputStream(new FileInputStream(nomArch));

            while (true) {
                Venta v = (Venta) in.readObject();
                v.mostrarDatos();
                System.out.println("--------------------------");
            }

        } catch (Exception e) {
            System.out.println("Fin del archivo.");
        }
    }
}
