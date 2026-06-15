package com.mycompany.proyecto;

import java.io.*;
import java.util.Scanner;

public class ArchProductoProcesado {
    private String nomArch;

    public ArchProductoProcesado(String nom) {
        nomArch = nom;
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
             ObjectOutputStream oos = existe ? new MiObjectOutputStreamProcesado(fos) : new ObjectOutputStream(fos)) {
            
            Scanner in = new Scanner(System.in);
            String resp;
            
            do {
                System.out.print("Código: ");
                int cod = in.nextInt();
                in.nextLine(); 
                
                System.out.print("Nombre: ");
                String nom = in.nextLine();
                
                System.out.print("Precio: ");
                double pre = in.nextDouble();
                
                System.out.print("Stock: ");
                int st = in.nextInt();
                in.nextLine(); 
                
                System.out.print("Descripción: ");
                String desc = in.nextLine();

                ProductoProcesado pp = new ProductoProcesado(cod, nom, pre, st, desc);
                oos.writeObject(pp);

                System.out.print("¿Desea continuar adicionando productos procesados? (s/n): ");
                resp = in.next();
            } while (resp.equalsIgnoreCase("s"));

        } catch (IOException e) {
            System.out.println("Error al adicionar datos en el archivo: " + e.getMessage());
        }
    }

    public void listar() {
        File file = new File(nomArch);
        if (!file.exists()) {
            System.out.println("El archivono existe");
            return;
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(nomArch))) {
            
            while (true) {
                try {
                    ProductoProcesado pp = (ProductoProcesado) ois.readObject();
                    pp.mostrar();
                } catch (EOFException e) {
                    break;
                }
            }
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error al recuperar los datos del archivo: " + e.getMessage());
        }
    }
}

