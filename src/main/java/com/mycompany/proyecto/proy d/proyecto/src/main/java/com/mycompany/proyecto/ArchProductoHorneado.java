package com.mycompany.proyecto;

import java.io.*;
import java.util.Scanner;

public class ArchProductoHorneado {
    private String nomArch;

    public ArchProductoHorneado(String nomArch) {
        this.nomArch = nomArch;
    }

    // 1. Método CREAR (Crea un archivo nuevo o limpia el existente)
    public void crear() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(nomArch))) {
            System.out.println("Archivo " + nomArch + " creado con éxito.");
        } catch (IOException e) {
            System.out.println("Error al crear el archivo: " + e.getMessage());
        }
    }

    // 2. Método ADICIONAR (Agrega objetos al final del archivo)
    public void adicionar() {
        File file = new File(nomArch);
        boolean existe = file.exists() && file.length() > 0;

        // Si no existe, usamos ObjectOutputStream normal; si existe, usamos nuestra clase modificada para no duplicar cabecera
        try (FileOutputStream fos = new FileOutputStream(file, true);
             ObjectOutputStream oos = existe ? new MiObjectOutputStream(fos) : new ObjectOutputStream(fos)) {
            
            Scanner in = new Scanner(System.in);
            String resp;
            
            do {
                System.out.println("--- Ingresar Datos de Producto Horneado ---");
                System.out.print("Código: ");
                int cod = in.nextInt();
                in.nextLine(); // Limpiar buffer
                
                System.out.print("Nombre: ");
                String nom = in.nextLine();
                
                System.out.print("Precio: ");
                double pre = in.nextDouble();
                
                System.out.print("Stock: ");
                int st = in.nextInt();
                in.nextLine(); // Limpiar buffer
                
                System.out.print("Fecha de Horneado (DD/MM/AAAA): ");
                String fecha = in.nextLine();

                // Instanciamos el objeto
                ProductoHorneado ph = new ProductoHorneado(cod, nom, pre, st, fecha);
                
                // Escribimos el objeto en el archivo
                oos.writeObject(ph);

                System.out.print("¿Desea continuar adicionando productos? (s/n): ");
                resp = in.next();
            } while (resp.equalsIgnoreCase("s"));

        } catch (IOException e) {
            System.out.println("Error al adicionar datos: " + e.getMessage());
        }
    }

    // 3. Método LISTAR (Lee y muestra todos los registros en consola)
    public void listar() {
        File file = new File(nomArch);
        if (!file.exists()) {
            System.out.println("El archivo " + nomArch + " no existe. Créelo primero.");
            return;
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(nomArch))) {
            System.out.println("\n=== LISTA DE PRODUCTOS HORNEADOS EN ARCHIVO ===");
            while (true) {
                try {
                    ProductoHorneado ph = (ProductoHorneado) ois.readObject();
                    ph.mostrar();
                    System.out.println("---------------------------------------");
                } catch (EOFException e) {
                    // Fin del archivo alcanzado de forma correcta
                    break;
                }
            }
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }
    }
}

/**
 * Clase auxiliar para evitar corrupción de cabeceras al usar el modo "append" (true)
 */
class MiObjectOutputStream extends ObjectOutputStream {
    public MiObjectOutputStream(OutputStream out) throws IOException {
        super(out);
    }

    @Override
    protected void writeStreamHeader() throws IOException {
        // Al resetear el encabezado, evitamos que falle al leer registros adicionales
        reset();
    }
}
