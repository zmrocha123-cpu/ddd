package com.mycompany.proyecto;

import java.io.*;

public class ArchCliente {

    private String nomArch;

    public ArchCliente(String n) {
    nomArch = n;
}

    public void crear() {
        try {
            File f = new File(nomArch);
            if (!f.exists()) {
                ObjectOutputStream out =
                        new ObjectOutputStream(new FileOutputStream(f));
                out.close();
            }
        } catch (IOException e) {
            System.out.println("Error al crear archivo");
        }
    }

    public void adicionar(Cliente c) {
        try {
            ObjectOutputStream out;

            File f = new File(nomArch);

            if (f.length() == 0) {
                out = new ObjectOutputStream(
                        new FileOutputStream(f, true));
            } else {
                out = new AddObjectOutputStream(
                        new FileOutputStream(f, true));
            }

            out.writeObject(c);
            out.close();

        } catch (IOException e) {
            System.out.println("Error al guardar");
        }
    }

    public void listar() {
        try {
            ObjectInputStream in =
                    new ObjectInputStream(new FileInputStream(nomArch));

            while (true) {
                Cliente c = (Cliente) in.readObject();
                c.mostrar();
            }

        } catch (Exception e) {
            System.out.println("Fin del archivo");
        }
    }
}