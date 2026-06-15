/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.proyecto;

/**
 * Clase Principal del Proyecto con Simulación en Memoria y Persistencia en Archivos Binarios
 * @author ANGEL ROCHA
 */
public class Proyecto {
    public static void main(String[] args) {
        
        //crea objetos sucursal
        Sucursal chiquiMarket = new Sucursal("Chiqui Market", "Monoblock,UMSA");
        Sucursal bioMarket = new Sucursal("BioMarket", "Carrera de Agronomia,UMSA");
        
        //*inventario chiqui
        Inventario iChiqui = chiquiMarket.getInventario();
        iChiqui.agregarProducto(new ProductoCultivado(101, "Yogur probiotico", 8.0, 50, "Organico"));
        iChiqui.agregarProducto(new ProductoCultivado(102, "Queso de quinua", 25.0, 20, "Sin conservantes"));
        iChiqui.agregarProducto(new ProductoHorneado(103, "Pan integral", 6.0, 30, "02/03/26"));
        
        //inventario bio
        Inventario iBio = bioMarket.getInventario();
        iBio.agregarProducto(new ProductoCultivado(201, "Mermelada de durazno", 12.0, 40, "Artisanal"));
        iBio.agregarProducto(new ProductoProcesado(202, "Embutido vegetal", 18.0, 25, "Sin gluten"));
        iBio.agregarProducto(new ProductoHorneado(203, "Pan de yuca", 7.0, 35, "03/06/26"));
        
        //muestra objeto e inventario inicial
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
        Cliente cliente = new Cliente("Ana Perez", "77889900");
        cliente.mostrar();
        System.out.println();
        
        // venta chiqui
        Venta ventaChiqui = new Venta(1, "24-05-2026", cliente);
        ProductoBase yogur = iChiqui.buscarProducto(101);
        ProductoBase pan = iChiqui.buscarProducto(103);
        if (yogur != null && pan != null) {
            ventaChiqui.agregarDetalle(new DetalleVenta(yogur, 3));
            ventaChiqui.agregarDetalle(new DetalleVenta(pan, 2));
            // bajar stock
            yogur.reducirStock(3);
            pan.reducirStock(2);
        }
        
        // venta bio
        Venta ventaBio = new Venta(2, "26-05-2026", cliente);
        ProductoBase mermelada = iBio.buscarProducto(201);
        ProductoBase panYuca = iBio.buscarProducto(203);
        if (mermelada != null && panYuca != null) {
            ventaBio.agregarDetalle(new DetalleVenta(mermelada, 2));
            ventaBio.agregarDetalle(new DetalleVenta(panYuca, 1));
            // stock
            mermelada.reducirStock(2);
            panYuca.reducirStock(1);
        }
        
        //despliegue de venta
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
        System.out.println();
        System.out.println("Problema 3");
        if (panYuca != null) {
            panYuca.setStock(3); 
        }
        iBio.verificarStock();
        System.out.println("[Comparar Sucursales]");
        chiquiMarket.compararVenta(bioMarket);
        System.out.println();
        System.out.println("Problema 4");
        ProductoBase prodBuscado = iChiqui.buscarProductoPorNombre("Pan integral");
        if (prodBuscado != null) {
            System.out.println("Producto encontrado exitosamente:");
            prodBuscado.mostrar();
        } else {
            System.out.println("No se encontro ningun producto con ese nombre.");
        }
        System.out.println();


        System.out.println("PERSISTENCIA: PRODUCTOS HORNEADOS");
        ArchProductoHorneado archHorneado = new ArchProductoHorneado("ProductosHorneados.dat");
        archHorneado.crear();       
        archHorneado.adicionar();   
        archHorneado.listar();      
        System.out.println("PERSISTENCIA: PRODUCTOS PROCESADOS");
        ArchProductoProcesado archProcesado = new ArchProductoProcesado("ProductosProcesados.dat");
        archProcesado.crear();      
        archProcesado.adicionar();  
        archProcesado.listar();     
        System.out.println("PERSISTENCIA: SUCURSALES");
        ArchSucursal archSucursal = new ArchSucursal("Sucursales.dat");
        archSucursal.crear();       
        archSucursal.adicionar();   
        archSucursal.listar();      
        System.out.println("PERSISTENCIA: VENTAS");
        ArchVenta archVenta = new ArchVenta("Ventas.dat");
        archVenta.crear();         
        archVenta.adicionar(ventaChiqui);    
        archVenta.listar();    
    }
}