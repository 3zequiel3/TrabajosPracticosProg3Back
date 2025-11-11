package main;

import TP1.TP1;
import TP2.TP2;
import TP3.TP3;
import TP4.TP4Hash;
import TP_1_Collections.TP_1_Collections;
import TP_2_Collections.TP_2_Collections;
import TP_3_Collections.TP_3_Collections;
import TP_DTOs_1.TP_DTOs_1;
import TP_DTOs_2.TP_DTOs_2;
import TP_Loombok_1.TP_Loombok_1;
import TP_Loombok_2.TP_Loombok_2;
import TP_Funcional.TP_Funcional;
import TP_Funcional_2.TP_Funcional_2;
import TP_Spring_1.TP_Spring_1;

import java.util.Scanner;

public class Index {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n╔════════════════════════════════════════════════╗");
            System.out.println("║   MENÚ PRINCIPAL - TRABAJOS PRÁCTICOS          ║");
            System.out.println("╚════════════════════════════════════════════════╝");
            System.out.println("1.  TP1 - Persona y Estudiante");
            System.out.println("2.  TP2 - Curso");
            System.out.println("3.  TP3 - Producto");
            System.out.println("4.  TP4 - HashMap");
            System.out.println("5.  TP Collections 1 - Alumno");
            System.out.println("6.  TP Collections 2 - Producto");
            System.out.println("7.  TP Collections 3 - Curso");
            System.out.println("8.  TP DTOs 1 - Producto y ProductoDTO");
            System.out.println("9.  TP DTOs 2 - ProductoRecord");
            System.out.println("10. TP Lombok 1 - Persona");
            System.out.println("11. TP Lombok 2 - Usuario");
            System.out.println("12. TP Funcional - Streams y Programación Funcional");
            System.out.println("13. TP Funcional 2 - Streams (Productos)");
            System.out.println("14. TP Spring 1 - JPA y Hibernate");
            System.out.println("0.  Salir");
            System.out.println("════════════════════════════════════════════════");
            System.out.print("Seleccione una opción: ");

            opcion = scanner.nextInt();
            scanner.nextLine(); // Limpiar buffer

            System.out.println("\n");

            switch (opcion) {
                case 1:
                    TP1.main(new String[]{});
                    break;
                case 2:
                    TP2.main(new String[]{});
                    break;
                case 3:
                    TP3.main(new String[]{});
                    break;
                case 4:
                    TP4Hash.main(new String[]{});
                    break;
                case 5:
                    TP_1_Collections.main(new String[]{});
                    break;
                case 6:
                    TP_2_Collections.main(new String[]{});
                    break;
                case 7:
                    TP_3_Collections.main(new String[]{});
                    break;
                case 8:
                    TP_DTOs_1.main(new String[]{});
                    break;
                case 9:
                    TP_DTOs_2.main(new String[]{});
                    break;
                case 10:
                    TP_Loombok_1.main(new String[]{});
                    break;
                case 11:
                    TP_Loombok_2.main(new String[]{});
                    break;
                case 12:
                    TP_Funcional.main(new String[]{});
                    break;
                case 13:
                    TP_Funcional_2.main(new String[]{});
                    break;
                case 14:
                    TP_Spring_1.main(new String[]{});
                    break;
                case 0:
                    System.out.println("¡Hasta luego!");
                    break;
                default:
                    System.out.println("❌ Opción inválida. Intente nuevamente.");
            }

            if (opcion != 0) {
                System.out.println("\nPresione Enter para continuar...");
                scanner.nextLine();
            }

        } while (opcion != 0);

        scanner.close();
    }
}
