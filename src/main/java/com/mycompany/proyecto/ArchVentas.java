package com.mycompany.proyecto;

import java.io.*;
import java.util.Scanner;

public class ArchVentas {
    private String nomArch;

    public ArchVentas(String nomArch) {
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
        Scanner sc = new Scanner(System.in);
        String resp;        
        ObjectOutputStream oos = null;        
        File archivo = new File(nomArch);

        try {            
            if (archivo.exists()) {                  
                oos = new AddObjectOutputStream(new FileOutputStream(nomArch, true));
            } else {
                oos = new ObjectOutputStream(new FileOutputStream(nomArch));
            }
            
            do {
                System.out.println("Datos de la Venta");
                System.out.print("Número de Venta: ");
                int num = sc.nextInt();
                sc.nextLine();
                
                System.out.print("Fecha");
                String fec = sc.nextLine();
                
                System.out.println("Cliente:");
                System.out.print("Nombre Cliente: ");
                String nomCli = sc.nextLine();
                System.out.print("Teléfono Cliente: ");
                String telCli = sc.nextLine();
                
                Cliente c = new Cliente(nomCli, telCli);
                Venta v = new Venta(num, fec, c);
                
                oos.writeObject(v); 

                System.out.print("¿Desea continuar adicionando ventas? (s/n): ");
                resp = sc.next();
                sc.nextLine(); 
            } while (resp.equalsIgnoreCase("s"));

        } catch (IOException e) {
            System.out.println("Error al adicionar datos en el archivo: " + e.getMessage());
        } finally {
            try {
                if (oos != null) {
                    oos.close();
                }
            } catch (IOException e) {
                System.out.println("Error al cerrar el archivo: " + e.getMessage());
            }
        }
    }

    public void listar() {
        File file = new File(nomArch);
        if (!file.exists()) {
            System.out.println("El archivo no existe.");
            return;
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(nomArch))) {
            while (true) {
                try {
                    Venta v = (Venta) ois.readObject();
                    v.mostrarDatos();
                } catch (EOFException e) {
                    break; 
                }
            }
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error al recuperar los datos del archivo: " + e.getMessage());
        }
    }
}