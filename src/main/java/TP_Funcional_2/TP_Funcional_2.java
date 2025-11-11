

package TP_Funcional_2;

import java.util.*;
import java.util.stream.Collectors;

public class TP_Funcional_2 {

    public static void main(String[] args) {
        // Crear lista de productos de ejemplo
        List<Producto> productos = Arrays.asList(
                new Producto("Laptop HP", "Electrónica", 850.00, 15),
                new Producto("Mouse Logitech", "Electrónica", 25.50, 100),
                new Producto("Teclado Mecánico", "Electrónica", 120.00, 45),
                new Producto("Monitor Samsung", "Electrónica", 320.00, 20),
                new Producto("Silla Gaming", "Muebles", 180.00, 8),
                new Producto("Escritorio", "Muebles", 250.00, 12),
                new Producto("Lámpara LED", "Muebles", 45.00, 30),
                new Producto("Notebook Lenovo", "Electrónica", 650.00, 10),
                new Producto("Auriculares Sony", "Electrónica", 95.00, 50),
                new Producto("Webcam Logitech", "Electrónica", 110.00, 25),
                new Producto("Estantería", "Muebles", 150.00, 5),
                new Producto("Mousepad XL", "Accesorios", 30.00, 80),
                new Producto("Cable HDMI", "Accesorios", 15.00, 150),
                new Producto("Hub USB", "Accesorios", 40.00, 60),
                new Producto("Soporte Monitor", "Accesorios", 55.00, 35)
        );

        System.out.println("=== TRABAJO PRÁCTICO - PROGRAMACIÓN FUNCIONAL (PRODUCTOS) ===\n");

        // 1. Listar productos con precio > 100, ordenados por precio descendente
        System.out.println("1. PRODUCTOS CON PRECIO MAYOR A $100 (ordenados por precio descendente):");
        System.out.println("─────────────────────────────────────────────────────────────────");
        List<Producto> productosMayor100 = productos.stream()
                .filter(p -> p.getPrecio() > 100)
                .sorted(Comparator.comparingDouble(Producto::getPrecio).reversed())
                .collect(Collectors.toList());

        productosMayor100.forEach(p ->
                System.out.printf("%-25s | Categoría: %-15s | Precio: $%.2f | Stock: %d\n",
                        p.getNombre(), p.getCategoria(), p.getPrecio(), p.getStock())
        );

        // 2. Agrupar productos por categoría y calcular stock total
        System.out.println("\n2. STOCK TOTAL POR CATEGORÍA:");
        System.out.println("─────────────────────────────────────────────────────────────────");
        Map<String, Integer> stockPorCategoria = productos.stream()
                .collect(Collectors.groupingBy(
                        Producto::getCategoria,
                        Collectors.summingInt(Producto::getStock)
                ));

        stockPorCategoria.forEach((categoria, stockTotal) ->
                System.out.printf("%-15s: %d unidades\n", categoria, stockTotal)
        );

        // Mostrar también los productos agrupados por categoría
        System.out.println("\n2.1. PRODUCTOS AGRUPADOS POR CATEGORÍA:");
        System.out.println("─────────────────────────────────────────────────────────────────");
        Map<String, List<Producto>> productosPorCategoria = productos.stream()
                .collect(Collectors.groupingBy(Producto::getCategoria));

        productosPorCategoria.forEach((categoria, listaProductos) -> {
            System.out.println("\nCategoría: " + categoria);
            listaProductos.forEach(p ->
                    System.out.printf("  - %-25s | Precio: $%-7.2f | Stock: %d\n",
                            p.getNombre(), p.getPrecio(), p.getStock())
            );
        });

        // 3. Generar String con formato "nombre;precio" separado por ";"
        System.out.println("\n3. LISTADO DE PRODUCTOS (formato: nombre;precio):");
        System.out.println("─────────────────────────────────────────────────────────────────");
        String listadoProductos = productos.stream()
                .map(p -> p.getNombre() + ";$" + String.format("%.2f", p.getPrecio()))
                .collect(Collectors.joining(" | "));

        System.out.println(listadoProductos);

        // Alternativa: cada producto en una línea
        System.out.println("\n3.1. LISTADO DE PRODUCTOS (una línea por producto):");
        System.out.println("─────────────────────────────────────────────────────────────────");
        String listadoProductosLineas = productos.stream()
                .map(p -> p.getNombre() + ";$" + String.format("%.2f", p.getPrecio()))
                .collect(Collectors.joining("\n"));

        System.out.println(listadoProductosLineas);

        // 4. Calcular precio promedio general y por categoría
        System.out.println("\n4. PRECIO PROMEDIO:");
        System.out.println("─────────────────────────────────────────────────────────────────");

        // Precio promedio general
        double promedioGeneral = productos.stream()
                .mapToDouble(Producto::getPrecio)
                .average()
                .orElse(0.0);

        System.out.printf("Precio promedio general: $%.2f\n", promedioGeneral);

        // Precio promedio por categoría
        System.out.println("\nPrecio promedio por categoría:");
        Map<String, Double> promedioPorCategoria = productos.stream()
                .collect(Collectors.groupingBy(
                        Producto::getCategoria,
                        Collectors.averagingDouble(Producto::getPrecio)
                ));

        promedioPorCategoria.forEach((categoria, promedio) ->
                System.out.printf("  %-15s: $%.2f\n", categoria, promedio)
        );

        // BONUS: Estadísticas completas por categoría
        System.out.println("\n5. ESTADÍSTICAS COMPLETAS POR CATEGORÍA:");
        System.out.println("─────────────────────────────────────────────────────────────────");
        productosPorCategoria.forEach((categoria, listaProductos) -> {
            DoubleSummaryStatistics precioStats = listaProductos.stream()
                    .mapToDouble(Producto::getPrecio)
                    .summaryStatistics();

            IntSummaryStatistics stockStats = listaProductos.stream()
                    .mapToInt(Producto::getStock)
                    .summaryStatistics();

            System.out.println("\nCategoría: " + categoria);
            System.out.printf("  Cantidad de productos: %d\n", precioStats.getCount());
            System.out.printf("  Precio promedio: $%.2f\n", precioStats.getAverage());
            System.out.printf("  Precio máximo: $%.2f\n", precioStats.getMax());
            System.out.printf("  Precio mínimo: $%.2f\n", precioStats.getMin());
            System.out.printf("  Stock total: %d unidades\n", stockStats.getSum());
            System.out.printf("  Stock promedio: %.2f unidades\n", stockStats.getAverage());

            // Valor total del inventario de esta categoría
            double valorTotal = listaProductos.stream()
                    .mapToDouble(p -> p.getPrecio() * p.getStock())
                    .sum();
            System.out.printf("  Valor total inventario: $%.2f\n", valorTotal);
        });

        // BONUS: Reportes adicionales
        System.out.println("\n6. REPORTES ADICIONALES:");
        System.out.println("─────────────────────────────────────────────────────────────────");

        // Producto más caro
        Optional<Producto> productoMasCaro = productos.stream()
                .max(Comparator.comparingDouble(Producto::getPrecio));
        productoMasCaro.ifPresent(p ->
                System.out.printf("Producto más caro: %s - $%.2f\n", p.getNombre(), p.getPrecio())
        );

        // Producto más barato
        Optional<Producto> productoMasBarato = productos.stream()
                .min(Comparator.comparingDouble(Producto::getPrecio));
        productoMasBarato.ifPresent(p ->
                System.out.printf("Producto más barato: %s - $%.2f\n", p.getNombre(), p.getPrecio())
        );

        // Valor total del inventario
        double valorTotalInventario = productos.stream()
                .mapToDouble(p -> p.getPrecio() * p.getStock())
                .sum();
        System.out.printf("Valor total del inventario: $%.2f\n", valorTotalInventario);

        // Productos con bajo stock (menos de 20 unidades)
        System.out.println("\nProductos con bajo stock (< 20 unidades):");
        productos.stream()
                .filter(p -> p.getStock() < 20)
                .sorted(Comparator.comparingInt(Producto::getStock))
                .forEach(p ->
                        System.out.printf("  ⚠ %-25s | Stock: %d | Categoría: %s\n",
                                p.getNombre(), p.getStock(), p.getCategoria())
                );

        System.out.println("\n=== CONCLUSIONES ===");
        System.out.println("✓ Expresiones Lambda + Streams: procesamiento de colecciones con mínima complejidad");
        System.out.println("✓ Operaciones terminales: útiles para agrupar productos, calcular totales y generar reportes");
        System.out.println("✓ Inmutabilidad: clave para evitar errores en sistemas de datos");
        System.out.println("✓ Programación funcional aplicada a contexto real de gestión de inventario");
    }
}
