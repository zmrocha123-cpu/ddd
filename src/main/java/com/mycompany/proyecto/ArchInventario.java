package com.mycompany.proyecto;

import java.io.*;

public class ArchInventario {

    private String nomArch;

    public ArchInventario(String nom) {
        nomArch = nom;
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

    // Guardar un inventario
    public void adicionar(Inventario inv) {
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

            out.writeObject(inv);
            out.close();

            System.out.println("Inventario guardado correctamente.");

        } catch (IOException e) {
            System.out.println("Error al guardar el inventario.");
        }
    }

    // Mostrar todos los inventarios guardados
    public void listar() {
        ObjectInputStream in = null;

        try {
            in = new ObjectInputStream(new FileInputStream(nomArch));

            while (true) {
                Inventario inv = (Inventario) in.readObject();
                inv.mostrar();
                System.out.println("------------------------");
            }

        } catch (Exception e) {
            System.out.println("Fin del archivo.");
        } finally {
            try {
                if (in != null)
                    in.close();
            } catch (IOException ex) {
            }
        }
    }
}
