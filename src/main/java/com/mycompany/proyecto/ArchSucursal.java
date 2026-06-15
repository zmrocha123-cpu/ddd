package com.mycompany.proyecto;

import java.io.*;
import java.util.Scanner;

public class ArchSucursal {
    private String nomArch;

    public ArchSucursal(String nomArch) {
        this.nomArch = nomArch;
    }

    public void crear() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(nomArch))) {
            System.out.println("Archivo creado con éxito.");
        } catch (IOException e) {
            System.out.println("Error al crear el archivo: " + e.getMessage());
        }
    }

    public void adicionar() {
        File file = new File(nomArch);
        boolean existe = file.exists() && file.length() > 0;

        try (FileOutputStream fos = new FileOutputStream(file, true);
             ObjectOutputStream oos = existe ? new MiObjectOutputStreamSucursal(fos) : new ObjectOutputStream(fos)) {
            
            Scanner in = new Scanner(System.in);
            in.useLocale(java.util.Locale.US); 
            String resp;
            
            do {
                System.out.println("\n--- Ingresar Datos de la Sucursal ---");
                System.out.print("Nombre de Sucursal: ");
                String nom = in.nextLine();
                
                System.out.print("Dirección: ");
                String dir = in.nextLine();

                Sucursal suc = new Sucursal(nom, dir);
                
                oos.writeObject(suc);

                System.out.print("¿Desea continuar adicionando sucursales? (s/n): ");
                resp = in.next();
                in.nextLine();
            } while (resp.equalsIgnoreCase("s"));

        } catch (IOException e) {
            System.out.println("Error al adicionar datos en el archivo: " + e.getMessage());
        }
    }

    public void listar() {
        File file = new File(nomArch);
        if (!file.exists()) {
            System.out.println("El archivo  no existe.");
            return;
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(nomArch))) {
            while (true) {
                try {
                    Sucursal suc = (Sucursal) ois.readObject();
                    suc.mostrar();
                    if (suc.getInventario() != null) {
                        System.out.println("Datos de su Inventario");
                        suc.getInventario().mostrar();
                    }
                } catch (EOFException e) {
                    break; 
                }
            }
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error al recuperar los datos del archivo: " + e.getMessage());
        }
    }
}
