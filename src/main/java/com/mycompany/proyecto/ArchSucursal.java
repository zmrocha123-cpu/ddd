package com.mycompany.proyecto;

import java.io.*;
import java.util.Scanner;

public class ArchSucursal {
    private String nomArch;

    public ArchSucursal(String nomArch) {
        this.nomArch = nomArch;
    }

    // Método CREAR: Inicializa el archivo binario limpio
    public void crear() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(nomArch))) {
            System.out.println("Archivo \"" + nomArch + "\" creado con éxito.");
        } catch (IOException e) {
            System.out.println("Error al crear el archivo: " + e.getMessage());
        }
    }

    // Método ADICIONAR: Permite agregar sucursales de manera interactiva por teclado
    public void adicionar() {
        File file = new File(nomArch);
        boolean existe = file.exists() && file.length() > 0;

        try (FileOutputStream fos = new FileOutputStream(file, true);
             ObjectOutputStream oos = existe ? new MiObjectOutputStreamSucursal(fos) : new ObjectOutputStream(fos)) {
            
            Scanner in = new Scanner(System.in);
            in.useLocale(java.util.Locale.US); // Forzar uso de puntos en decimales si fuera necesario
            String resp;
            
            do {
                System.out.println("\n--- Ingresar Datos de la Sucursal ---");
                System.out.print("Nombre de Sucursal: ");
                String nom = in.nextLine();
                
                System.out.print("Dirección: ");
                String dir = in.nextLine();

                // Instanciamos el objeto Sucursal (el inventario nace vacío automáticamente)
                Sucursal suc = new Sucursal(nom, dir);
                
                // Escribimos el objeto completo en el archivo binario
                oos.writeObject(suc);

                System.out.print("¿Desea continuar adicionando sucursales? (s/n): ");
                resp = in.next();
                in.nextLine(); // Limpiar el buffer
            } while (resp.equalsIgnoreCase("s"));

        } catch (IOException e) {
            System.out.println("Error al adicionar datos en el archivo: " + e.getMessage());
        }
    }

    // Método LISTAR: Recupera secuencialmente todas las sucursales almacenadas
    public void listar() {
        File file = new File(nomArch);
        if (!file.exists()) {
            System.out.println("El archivo \"" + nomArch + "\" no existe. Por favor, créelo primero.");
            return;
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(nomArch))) {
            System.out.println("\n=======================================================");
            System.out.println("====== REPORTE: SUCURSALES EN ARCHIVO BINARIO ======");
            System.out.println("=======================================================");
            
            while (true) {
                try {
                    Sucursal suc = (Sucursal) ois.readObject();
                    suc.mostrar();
                    // Opcional: Si quieres ver también el inventario que tiene dentro la sucursal
                    if (suc.getInventario() != null) {
                        System.out.println("-> Datos de su Inventario interno:");
                        suc.getInventario().mostrar();
                    }
                    System.out.println("-------------------------------------------------------");
                } catch (EOFException e) {
                    break; // Fin del archivo alcanzado correctamente
                }
            }
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error al recuperar los datos del archivo: " + e.getMessage());
        }
    }
}

/**
 * Clase de soporte para evitar duplicar cabeceras en el archivo dinámico
 */
class MiObjectOutputStreamSucursal extends ObjectOutputStream {
    public MiObjectOutputStreamSucursal(OutputStream out) throws IOException {
        super(out);
    }

    @Override
    protected void writeStreamHeader() throws IOException {
        reset();
    }
}