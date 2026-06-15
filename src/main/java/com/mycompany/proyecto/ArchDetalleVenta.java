package com.mycompany.proyecto;

import java.io.*;

public class ArchDetalleVenta {

    private String nomArch;

    public ArchDetalleVenta(String nom) {
        nomArch = nom;
    }

    public void crear() {
        try {
            File archivo = new File(nomArch);

            if (!archivo.exists()) {
                ObjectOutputStream out =
                        new ObjectOutputStream(new FileOutputStream(nomArch));
                out.close();
            }

        } catch (IOException e) {
            System.out.println("Error al crear archivo");
        }
    }

    public void adicionar(DetalleVenta d) {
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

            out.writeObject(d);
            out.close();

        } catch (IOException e) {
            System.out.println("Error al guardar detalle");
        }
    }

    public void listar() {
        ObjectInputStream in = null;

        try {
            in = new ObjectInputStream(
                    new FileInputStream(nomArch));

            while (true) {
                DetalleVenta d =
                        (DetalleVenta) in.readObject();

                d.mostrar();
                System.out.println("----------------");
            }

        } catch (Exception e) {
            System.out.println("Fin del archivo");
        } finally {
            try {
                if (in != null)
                    in.close();
            } catch (IOException ex) {
            }
        }
    }
}
