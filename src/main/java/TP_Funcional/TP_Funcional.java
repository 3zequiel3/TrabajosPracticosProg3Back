package TP_Funcional;

import java.util.*;
import java.util.stream.Collectors;

public class TP_Funcional {

    public static void main(String[] args) {
        // Crear lista de alumnos de ejemplo
        List<Alumno> alumnos = Arrays.asList(
                new Alumno("Juan Pérez", 8.5, "Programación III"),
                new Alumno("María García", 9.0, "Programación III"),
                new Alumno("Carlos López", 6.0, "Programación III"),
                new Alumno("Ana Martínez", 7.5, "Base de Datos"),
                new Alumno("Pedro Rodríguez", 5.5, "Base de Datos"),
                new Alumno("Laura Fernández", 9.5, "Base de Datos"),
                new Alumno("Diego Sánchez", 8.0, "Algoritmos"),
                new Alumno("Sofía Gómez", 7.0, "Algoritmos"),
                new Alumno("Martín Torres", 6.5, "Algoritmos"),
                new Alumno("Lucía Ramírez", 10.0, "Programación III")
        );

        System.out.println("=== TRABAJO PRÁCTICO - PROGRAMACIÓN FUNCIONAL ===\n");

        // 1. Obtener nombres de alumnos aprobados (nota ≥ 7) en mayúsculas y ordenados
        System.out.println("1. ALUMNOS APROBADOS (nota ≥ 7) - Nombres en mayúsculas y ordenados:");
        List<String> aprobados = alumnos.stream()
                .filter(alumno -> alumno.getNota() >= 7)
                .map(alumno -> alumno.getNombre().toUpperCase())
                .sorted()
                .collect(Collectors.toList());
        
        aprobados.forEach(System.out::println);
        
        // 2. Calcular el promedio general de notas
        System.out.println("\n2. PROMEDIO GENERAL DE NOTAS:");
        double promedioGeneral = alumnos.stream()
                .mapToDouble(Alumno::getNota)
                .average()
                .orElse(0.0);
        
        System.out.printf("Promedio: %.2f\n", promedioGeneral);

        // 3. Agrupar alumnos por curso
        System.out.println("\n3. ALUMNOS AGRUPADOS POR CURSO:");
        Map<String, List<Alumno>> alumnosPorCurso = alumnos.stream()
                .collect(Collectors.groupingBy(Alumno::getCurso));
        
        alumnosPorCurso.forEach((curso, listaAlumnos) -> {
            System.out.println("\nCurso: " + curso);
            listaAlumnos.forEach(alumno -> 
                System.out.printf("  - %s (Nota: %.1f)\n", alumno.getNombre(), alumno.getNota())
            );
        });

        // 4. Obtener los 3 mejores promedios
        System.out.println("\n4. TOP 3 MEJORES PROMEDIOS POR CURSO:");
        Map<String, Double> promediosPorCurso = alumnos.stream()
                .collect(Collectors.groupingBy(
                        Alumno::getCurso,
                        Collectors.averagingDouble(Alumno::getNota)
                ));

        promediosPorCurso.entrySet().stream()
                .sorted(Map.Entry.<String, Double>comparingByValue().reversed())
                .limit(3)
                .forEach(entry -> 
                    System.out.printf("%s: %.2f\n", entry.getKey(), entry.getValue())
                );

        // BONUS: Obtener los 3 alumnos con mejores notas individuales
        System.out.println("\n4.1. TOP 3 ALUMNOS CON MEJORES NOTAS:");
        alumnos.stream()
                .sorted(Comparator.comparingDouble(Alumno::getNota).reversed())
                .limit(3)
                .forEach(alumno -> 
                    System.out.printf("%s - Nota: %.1f - Curso: %s\n", 
                            alumno.getNombre(), alumno.getNota(), alumno.getCurso())
                );

        // Demostración adicional: Estadísticas por curso
        System.out.println("\n5. ESTADÍSTICAS DETALLADAS POR CURSO:");
        alumnosPorCurso.forEach((curso, listaAlumnos) -> {
            DoubleSummaryStatistics stats = listaAlumnos.stream()
                    .mapToDouble(Alumno::getNota)
                    .summaryStatistics();
            
            System.out.println("\nCurso: " + curso);
            System.out.printf("  Cantidad de alumnos: %d\n", stats.getCount());
            System.out.printf("  Nota promedio: %.2f\n", stats.getAverage());
            System.out.printf("  Nota máxima: %.2f\n", stats.getMax());
            System.out.printf("  Nota mínima: %.2f\n", stats.getMin());
            
            long aprobadosCurso = listaAlumnos.stream()
                    .filter(a -> a.getNota() >= 7)
                    .count();
            System.out.printf("  Aprobados: %d\n", aprobadosCurso);
        });

        System.out.println("\n=== CONCLUSIONES ===");
        System.out.println("✓ Stream: flujo de datos para transformaciones (map, filter, sorted)");
        System.out.println("✓ Operaciones terminales: producen resultado final (collect, reduce, forEach)");
        System.out.println("✓ Collectors: permiten agrupar, contar, promediar, etc.");
        System.out.println("✓ Enfoque declarativo más claro que código imperativo");
    }

    public static void ejecutar() {
        main(null);
    }
}