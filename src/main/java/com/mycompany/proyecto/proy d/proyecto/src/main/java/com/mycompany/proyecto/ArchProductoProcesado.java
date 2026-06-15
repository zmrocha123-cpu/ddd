package com.mycompany.proyecto;

import java.io.*;
import java.util.Scanner;

public class ArchProductoProcesado {
    private String nomArch;

    public ArchProductoProcesado(String nomArch) {
        this.nomArch = nomArch;
    }

    // Método CREAR: Inicializa un archivo limpio y vacío en el disco
    public void crear() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(nomArch))) {
            System.out.println("Archivo \"" + nomArch + "\" creado con éxito.");
        } catch (IOException e) {
            System.out.println("Error al crear el archivo: " + e.getMessage());
        }
    }

    // Método ADICIONAR: Permite agregar registros dinámicamente al final del archivo
    public void adicionar() {
        File file = new File(nomArch);
        boolean existe = file.exists() && file.length() > 0;

        try (FileOutputStream fos = new FileOutputStream(file, true);
             ObjectOutputStream oos = existe ? new MiObjectOutputStreamProcesado(fos) : new ObjectOutputStream(fos)) {
            
            Scanner in = new Scanner(System.in);
            String resp;
            
            do {
                System.out.println("\n--- Ingresar Datos de Producto Procesado ---");
                System.out.print("Código: ");
                int cod = in.nextInt();
                in.nextLine(); // Limpiar el buffer de lectura
                
                System.out.print("Nombre: ");
                String nom = in.nextLine();
                
                System.out.print("Precio: ");
                double pre = in.nextDouble();
                
                System.out.print("Stock: ");
                int st = in.nextInt();
                in.nextLine(); // Limpiar el buffer de lectura
                
                System.out.print("Descripción: ");
                String desc = in.nextLine();

                // Instanciación del objeto con los datos capturados
                ProductoProcesado pp = new ProductoProcesado(cod, nom, pre, st, desc);
                
                // Escritura física del objeto en el flujo de salida
                oos.writeObject(pp);

                System.out.print("¿Desea continuar adicionando productos procesados? (s/n): ");
                resp = in.next();
            } while (resp.equalsIgnoreCase("s"));

        } catch (IOException e) {
            System.out.println("Error al adicionar datos en el archivo: " + e.getMessage());
        }
    }

    // Método LISTAR: Lee de forma secuencial y muestra todos los objetos persistidos
    public void listar() {
        File file = new File(nomArch);
        if (!file.exists()) {
            System.out.println("El archivo \"" + nomArch + "\" no existe. Por favor, créelo primero.");
            return;
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(nomArch))) {
            System.out.println("\n=======================================================");
            System.out.println("=== REPORTE: PRODUCTOS PROCESADOS EN ARCHIVO BINARIO ===");
            System.out.println("=======================================================");
            
            while (true) {
                try {
                    // Lectura y casteo del flujo binario hacia la clase correspondiente
                    ProductoProcesado pp = (ProductoProcesado) ois.readObject();
                    pp.mostrar();
                    System.out.println("-------------------------------------------------------");
                } catch (EOFException e) {
                    // Fin del Archivo (End Of File) alcanzado de manera normal y correcta
                    break;
                }
            }
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error al recuperar los datos del archivo: " + e.getMessage());
        }
    }
}

/**
 * Clase de soporte técnica para sobreescribir el encabezado de flujo dinámico de Java
 */
class MiObjectOutputStreamProcesado extends ObjectOutputStream {
    public MiObjectOutputStreamProcesado(OutputStream out) throws IOException {
        super(out);
    }

    @Override
    protected void writeStreamHeader() throws IOException {
        // Ejecuta un reinicio en lugar de re-escribir una cabecera serializada corrupta
        reset();
    }
}