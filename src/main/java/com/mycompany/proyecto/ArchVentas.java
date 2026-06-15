package com.mycompany.proyecto;

import java.io.*;
import java.util.Scanner;

public class ArchVentas {
    private String nomArch;

    public ArchVentas(String nomArch) {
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

    // Método ADICIONAR: Permite registrar una venta desde la consola
    public void adicionar() {
        File file = new File(nomArch);
        boolean existe = file.exists() && file.length() > 0;

        try (FileOutputStream fos = new FileOutputStream(file, true);
             ObjectOutputStream oos = existe ? new MiObjectOutputStreamVentas(fos) : new ObjectOutputStream(fos)) {
            
            Scanner in = new Scanner(System.in);
            String resp;
            
            do {
                System.out.println("\n--- Ingresar Datos de la Venta ---");
                System.out.print("Número de Venta: ");
                int num = in.nextInt();
                in.nextLine(); // Limpiar buffer
                
                System.out.print("Fecha (DD-MM-AAAA): ");
                String fec = in.nextLine();
                
                System.out.println("-> Datos del Cliente:");
                System.out.print("   Nombre Cliente: ");
                String nomCli = in.nextLine();
                System.out.print("   Teléfono Cliente: ");
                String telCli = in.nextLine();
                
                // Creamos el objeto Cliente intermedio
                Cliente c = new Cliente(nomCli, telCli);
                
                // Instanciamos el objeto principal Venta (nace con su arreglo de detalles vacío)
                Venta v = new Venta(num, fec, c);
                
                // Guardamos el objeto completo de la venta en el archivo binario
                oos.writeObject(v);

                System.out.print("¿Desea continuar adicionando ventas? (s/n): ");
                resp = in.next();
                in.nextLine(); // Limpiar buffer
            } while (resp.equalsIgnoreCase("s"));

        } catch (IOException e) {
            System.out.println("Error al adicionar datos en el archivo: " + e.getMessage());
        }
    }

    // Método LISTAR: Recupera secuencialmente todas las ventas guardadas
    public void listar() {
        File file = new File(nomArch);
        if (!file.exists()) {
            System.out.println("El archivo \"" + nomArch + "\" no existe. Por favor, créelo primero.");
            return;
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(nomArch))) {
            System.out.println("\n=======================================================");
            System.out.println("======= REPORTE: GESTIÓN DE VENTAS EN ARCHIVO ========");
            System.out.println("=======================================================");
            
            while (true) {
                try {
                    Venta v = (Venta) ois.readObject();
                    v.mostrarDatos();
                    System.out.println("-------------------------------------------------------");
                } catch (EOFException e) {
                    break; // Fin del archivo alcanzado de forma normal
                }
            }
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error al recuperar los datos del archivo: " + e.getMessage());
        }
    }
}

/**
 * Clase de soporte técnico para evitar la corrupción de las cabeceras ObjectStream
 */
class MiObjectOutputStreamVentas extends ObjectOutputStream {
    public MiObjectOutputStreamVentas(OutputStream out) throws IOException {
        super(out);
    }

    @Override
    protected void writeStreamHeader() throws IOException {
        reset();
    }
}