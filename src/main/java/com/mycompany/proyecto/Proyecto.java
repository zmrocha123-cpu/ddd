/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.proyecto;

/**
 *
 * @author ANGEL ROCHA
 */
public class Proyecto {
    public static void main(String[] args) {
        //*crea objetos
        Sucursal chiquiMarket=new Sucursal("Chiqui Market","Monoblock,UMSA");
        Sucursal bioMarket=new Sucursal("BioMarket","Carrera de Agronomia,UMSA");
        //*inventario chiqui
        Inventario iChiqui=chiquiMarket.getInventario();
        iChiqui.agregarProducto(new ProductoCultivado(101,"Yogur probiotico",8.0,50,"Organico"));
        iChiqui.agregarProducto(new ProductoCultivado(102,"Queso de quinua",25.0,20,"Sin conservantes"));
        iChiqui.agregarProducto(new ProductoHorneado(103,"Pan integral",6.0,30,"02/03/26"));
        //inventario bio
        Inventario iBio=bioMarket.getInventario();
        iBio.agregarProducto(new ProductoCultivado(201,"Mermelada de durazno",12.0,40,"Artisanal"));
        iBio.agregarProducto(new ProductoProcesado(202,"Embutido vegetal",18.0,25,"Sin gluten"));
        iBio.agregarProducto(new ProductoHorneado(203,"Pan de yuca",7.0,35,"03/06/26"));
        //muestra objeto e inventario
        System.out.println("SUCURSAL");
        chiquiMarket.mostrar();
        System.out.println("Inventario Chiqui Market:");
        iChiqui.mostrar();
        System.out.println();
        System.out.println("SUCURSAL");
        bioMarket.mostrar();
        System.out.println("Inventario BioMarket:");
        iBio.mostrar();
        System.out.println();
        // cliente
        Cliente cliente=new Cliente("Ana Perez", "77889900");
        cliente.mostrar();
        //* venta chiqui
        Venta ventaChiqui=new Venta(1,"24-05-2026",cliente);
        ProductoBase yogur=iChiqui.buscarProducto(101);
        ProductoBase pan=iChiqui.buscarProducto(103);
        if (yogur!=null&& pan!=null) {
            ventaChiqui.agregarDetalle(new DetalleVenta(yogur,3));
            ventaChiqui.agregarDetalle(new DetalleVenta(pan,2));
        }
        // venta bio
        Venta ventaBio=new Venta(2,"26-05-2026",cliente);
        ProductoBase mermelada=iBio.buscarProducto(201);
        ProductoBase panYuca=iBio.buscarProducto(203);
        if (mermelada!=null&&panYuca!=null) {
            ventaBio.agregarDetalle(new DetalleVenta(mermelada,2));
            ventaBio.agregarDetalle(new DetalleVenta(panYuca,1));
        }
        //venta
        System.out.println("VENTAS");
        ventaChiqui.mostrar();
        System.out.println();
        ventaBio.mostrar();
        System.out.println();
        //* inventario despues de la venta
        System.out.println("INVENTARIO ACTUALIZADO");
        System.out.println("Chiqui Market:");
        iChiqui.mostrar();
        System.out.println();
        System.out.println("BioMarket:");
        iBio.mostrar();
        chiquiMarket.registrarVenta(ventaChiqui);
        bioMarket.registrarVenta(ventaBio);

        // =========================================================================
        System.out.println("Problema 2");
        // CORRECCIÓN: Se cambió el nombre de la variable 'c' a 'prodFalso' para evitar conflictos
        ProductoBase prodFalso = new ProductoCultivado(101, "Yogur Falso", 10.0, 5, "Invernadero");
        iChiqui.agregarProducto(prodFalso); 
        System.out.println();

        // =========================================================================
        System.out.println("Problema 3");
        if (panYuca != null) {
            panYuca.setStock(3); 
        }
        iBio.verificarStock();
        System.out.println("[Comparar Sucursales]");
        chiquiMarket.compararVenta(bioMarket);
        System.out.println();

        // =========================================================================
        System.out.println("Problema 4");
        ProductoBase prodBuscado = iChiqui.buscarProductoPorNombre("Pan integral");
        if (prodBuscado != null) {
            System.out.println("Producto encontrado exitosamente:");
            prodBuscado.mostrar();
        } else {
            System.out.println("No se encontro ningun producto con ese nombre.");
        }
        System.out.println();

        // =========================================================================
        System.out.println("Problema 5");
        Venta[] listaVentas = {ventaChiqui, ventaBio};
        
        // CORRECCIÓN: Nos aseguramos de inicializar las variables correctamente en el arreglo
        ProductoBase[] listaProductos = {yogur, pan, mermelada, panYuca};
        
        String mesBuscar = "-05-2026";
        System.out.println("Ventas del mes (" + mesBuscar + "):");
        for (int i = 0; i < listaVentas.length; i++) {
            if (listaVentas[i] != null && listaVentas[i].getFecha().contains(mesBuscar)) {
                System.out.println("- Venta Nro " + listaVentas[i].getNumero() + " | Total: $" + listaVentas[i].calcularTotal());
            }
        }
        
        System.out.println("\nCliente mas frecuente:");
        System.out.println("- " + cliente.getNombre() + " ha realizado transacciones.");
        
        // CORRECCIÓN: Agregamos una verificación para evitar que de NullPointerException si algún producto falló
        ProductoBase masVendido = listaProductos[0];
        for (int i = 1; i < listaProductos.length; i++) {
            if (listaProductos[i] != null && masVendido != null) {
                if (listaProductos[i].getUnidadesVendidas() > masVendido.getUnidadesVendidas()) {
                    masVendido = listaProductos[i];
                }
            }
        }
        
        if (masVendido != null) {
            System.out.println("\nProducto mas vendido global:");
            System.out.println("- " + masVendido.getNombre() + " (" + masVendido.getUnidadesVendidas() + " unidades totales)");
        }
    }
    
}