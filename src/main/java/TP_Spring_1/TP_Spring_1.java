package TP_Spring_1;

import config.DatabaseConfig;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;

import java.time.LocalDate;
import java.util.List;

public class TP_Spring_1 {

    public static void main(String[] args) {
        EntityManager em = null;

        try {
            em = DatabaseConfig.getEntityManager();
            
            System.out.println("\n=== TRABAJO PRÁCTICO - SPRING JPA ===\n");

            // ========== PERSISTENCIA DE DATOS ==========
            System.out.println("1. PERSISTIENDO DATOS...");
            persistirDatos(em);

            // ========== CONSULTAS ==========
            System.out.println("\n2. EJECUTANDO CONSULTAS...\n");

            // 3. Listar pacientes mayores de 30 años
            listarPacientesMayores30(em);

            // 4. Obtener consultas de un médico específico
            obtenerConsultasPorMedico(em);

            // 5. Mostrar medicamentos de un paciente
            mostrarMedicamentosPaciente(em);

            // 6. Listar consultas con diagnóstico y nombre del paciente
            listarConsultasConPaciente(em);

            // 7. Calcular promedio de edad de pacientes
            calcularPromedioEdad(em);

            // 8. Listar pacientes por obra social
            listarPacientesPorObraSocial(em);

            // 9. Mostrar médicos con cantidad de consultas
            mostrarMedicosConCantidadConsultas(em);

            // 10. Obtener pacientes con su historia clínica
            obtenerPacientesConHistoriaClinica(em);

            System.out.println("\n=== PROCESO COMPLETADO EXITOSAMENTE ===");

        } catch (Exception e) {
            System.err.println("Error en la ejecución del programa");
            e.printStackTrace();
        } finally {
            if (em != null && em.isOpen()) {
                em.close();
            }
            DatabaseConfig.closeEntityManagerFactory();
        }
    }

    private static void persistirDatos(EntityManager em) {
        em.getTransaction().begin();

        try {
            // ========== CREAR 3 PACIENTES ==========
            Paciente paciente1 = new Paciente();
            paciente1.setNombre("Carlos");
            paciente1.setApellido("Gómez");
            paciente1.setEdad(35);
            paciente1.setDNI(30123456);
            paciente1.setObraSocial("OSDE");
            paciente1.setFechaNacimiento(LocalDate.of(1988, 5, 15));
            paciente1.setSexo('M');

            Paciente paciente2 = new Paciente();
            paciente2.setNombre("María");
            paciente2.setApellido("López");
            paciente2.setEdad(28);
            paciente2.setDNI(32456789);
            paciente2.setObraSocial("Swiss Medical");
            paciente2.setFechaNacimiento(LocalDate.of(1995, 8, 20));
            paciente2.setSexo('F');

            Paciente paciente3 = new Paciente();
            paciente3.setNombre("Juan");
            paciente3.setApellido("Pérez");
            paciente3.setEdad(42);
            paciente3.setDNI(28987654);
            paciente3.setObraSocial("OSDE");
            paciente3.setFechaNacimiento(LocalDate.of(1981, 3, 10));
            paciente3.setSexo('M');

            em.persist(paciente1);
            em.persist(paciente2);
            em.persist(paciente3);

            // ========== CREAR 2 MÉDICOS ==========
            Medico medico1 = new Medico();
            medico1.setNombre("Ana");
            medico1.setApellido("Martínez");
            medico1.setEdad(45);
            medico1.setEspecialidad("Cardiología");
            medico1.setMatricula("MP12345");

            Medico medico2 = new Medico();
            medico2.setNombre("Roberto");
            medico2.setApellido("Sánchez");
            medico2.setEdad(38);
            medico2.setEspecialidad("Clínica Médica");
            medico2.setMatricula("MP67890");

            em.persist(medico1);
            em.persist(medico2);

            // ========== CREAR 3 MEDICAMENTOS ==========
            Medicamento medicamento1 = new Medicamento();
            medicamento1.setNombre("Ibuprofeno");
            medicamento1.setDroga("Ibuprofeno");
            medicamento1.setPesoEnGramos(400);

            Medicamento medicamento2 = new Medicamento();
            medicamento2.setNombre("Amoxicilina");
            medicamento2.setDroga("Amoxicilina");
            medicamento2.setPesoEnGramos(500);

            Medicamento medicamento3 = new Medicamento();
            medicamento3.setNombre("Paracetamol");
            medicamento3.setDroga("Paracetamol");
            medicamento3.setPesoEnGramos(650);

            em.persist(medicamento1);
            em.persist(medicamento2);
            em.persist(medicamento3);

            // ========== ASOCIAR MEDICAMENTOS A PACIENTES ==========
            paciente1.getMedicamentos().add(medicamento1);
            paciente1.getMedicamentos().add(medicamento2);
            paciente2.getMedicamentos().add(medicamento3);
            paciente3.getMedicamentos().add(medicamento1);
            paciente3.getMedicamentos().add(medicamento3);

            // ========== CREAR 2 HISTORIAS CLÍNICAS ==========
            HistoriaClinica historia1 = new HistoriaClinica();
            historia1.setDescripcion("Paciente con hipertensión controlada. Antecedentes familiares de diabetes.");
            historia1.setPaciente(paciente1);
            paciente1.setHistoriaClinica(historia1);

            HistoriaClinica historia2 = new HistoriaClinica();
            historia2.setDescripcion("Paciente sin antecedentes relevantes. Controles anuales.");
            historia2.setPaciente(paciente2);
            paciente2.setHistoriaClinica(historia2);

            em.persist(historia1);
            em.persist(historia2);

            // ========== CREAR 4 CONSULTAS ==========
            Consulta consulta1 = new Consulta();
            consulta1.setFecha(LocalDate.of(2024, 1, 15));
            consulta1.setDiagnostico("Control rutinario - Presión arterial normal");
            consulta1.setPaciente(paciente1);
            consulta1.setMedico(medico1);

            Consulta consulta2 = new Consulta();
            consulta2.setFecha(LocalDate.of(2024, 2, 20));
            consulta2.setDiagnostico("Infección respiratoria leve");
            consulta2.setPaciente(paciente2);
            consulta2.setMedico(medico2);

            Consulta consulta3 = new Consulta();
            consulta3.setFecha(LocalDate.of(2024, 3, 10));
            consulta3.setDiagnostico("Dolor de cabeza recurrente - Migraña");
            consulta3.setPaciente(paciente3);
            consulta3.setMedico(medico2);

            Consulta consulta4 = new Consulta();
            consulta4.setFecha(LocalDate.of(2024, 4, 5));
            consulta4.setDiagnostico("Control de hipertensión - Ajuste de medicación");
            consulta4.setPaciente(paciente1);
            consulta4.setMedico(medico1);

            em.persist(consulta1);
            em.persist(consulta2);
            em.persist(consulta3);
            em.persist(consulta4);

            em.getTransaction().commit();
            System.out.println("✓ Datos persistidos correctamente");
            System.out.println("  - 3 Pacientes");
            System.out.println("  - 2 Médicos");
            System.out.println("  - 3 Medicamentos");
            System.out.println("  - 2 Historias Clínicas");
            System.out.println("  - 4 Consultas");

        } catch (Exception e) {
            em.getTransaction().rollback();
            System.err.println("✗ Error al persistir datos");
            e.printStackTrace();
            throw e;
        }
    }

    // 3. Listar pacientes mayores de 30 años
    private static void listarPacientesMayores30(EntityManager em) {
        System.out.println("\n3. PACIENTES MAYORES DE 30 AÑOS:");
        System.out.println("─────────────────────────────────────────────────────────");
        
        TypedQuery<Paciente> query = em.createQuery(
            "SELECT p FROM Paciente p WHERE p.edad > 30", Paciente.class);
        List<Paciente> pacientes = query.getResultList();

        pacientes.forEach(p -> 
            System.out.printf("%-15s %-15s | Edad: %d años | DNI: %d | Obra Social: %s\n", 
                p.getNombre(), p.getApellido(), p.getEdad(), p.getDNI(), p.getObraSocial())
        );
    }

    // 4. Obtener consultas de un médico específico
    private static void obtenerConsultasPorMedico(EntityManager em) {
        System.out.println("\n4. CONSULTAS DEL DR./DRA. MARTÍNEZ:");
        System.out.println("─────────────────────────────────────────────────────────");
        
        TypedQuery<Consulta> query = em.createQuery(
            "SELECT c FROM Consulta c JOIN FETCH c.paciente WHERE c.medico.apellido = :apellido", 
            Consulta.class);
        query.setParameter("apellido", "Martínez");
        List<Consulta> consultas = query.getResultList();

        consultas.forEach(c -> 
            System.out.printf("Fecha: %s | Diagnóstico: %s | Paciente: %s %s\n", 
                c.getFecha(), c.getDiagnostico(), 
                c.getPaciente().getNombre(), c.getPaciente().getApellido())
        );
    }

    // 5. Mostrar medicamentos de un paciente
    private static void mostrarMedicamentosPaciente(EntityManager em) {
        System.out.println("\n5. MEDICAMENTOS DEL PACIENTE GÓMEZ:");
        System.out.println("─────────────────────────────────────────────────────────");
        
        TypedQuery<Paciente> query = em.createQuery(
            "SELECT p FROM Paciente p LEFT JOIN FETCH p.medicamentos WHERE p.apellido = :apellido", 
            Paciente.class);
        query.setParameter("apellido", "Gómez");
        Paciente paciente = query.getSingleResult();

        System.out.printf("Paciente: %s %s\n", paciente.getNombre(), paciente.getApellido());
        System.out.println("Medicamentos:");
        paciente.getMedicamentos().forEach(m -> 
            System.out.printf("  - %-20s | Droga: %-20s | Dosis: %d mg\n", 
                m.getNombre(), m.getDroga(), m.getPesoEnGramos())
        );
    }

    // 6. Listar consultas con diagnóstico y nombre del paciente
    private static void listarConsultasConPaciente(EntityManager em) {
        System.out.println("\n6. TODAS LAS CONSULTAS CON DIAGNÓSTICO:");
        System.out.println("─────────────────────────────────────────────────────────");
        
        TypedQuery<Consulta> query = em.createQuery(
            "SELECT c FROM Consulta c JOIN FETCH c.paciente JOIN FETCH c.medico ORDER BY c.fecha", 
            Consulta.class);
        List<Consulta> consultas = query.getResultList();

        consultas.forEach(c -> 
            System.out.printf("%-25s %-25s | Fecha: %s | Médico: Dr./Dra. %s\n", 
                c.getPaciente().getNombre() + " " + c.getPaciente().getApellido(),
                c.getDiagnostico(),
                c.getFecha(), 
                c.getMedico().getApellido())
        );
    }

    // 7. Calcular promedio de edad de pacientes
    private static void calcularPromedioEdad(EntityManager em) {
        System.out.println("\n7. PROMEDIO DE EDAD DE PACIENTES:");
        System.out.println("─────────────────────────────────────────────────────────");
        
        TypedQuery<Double> query = em.createQuery(
            "SELECT AVG(p.edad) FROM Paciente p", Double.class);
        Double promedio = query.getSingleResult();

        System.out.printf("Promedio de edad: %.2f años\n", promedio);
    }

    // 8. Listar pacientes por obra social
    private static void listarPacientesPorObraSocial(EntityManager em) {
        System.out.println("\n8. PACIENTES CON OBRA SOCIAL OSDE:");
        System.out.println("─────────────────────────────────────────────────────────");
        
        TypedQuery<Paciente> query = em.createQuery(
            "SELECT p FROM Paciente p WHERE p.obraSocial = :obraSocial", Paciente.class);
        query.setParameter("obraSocial", "OSDE");
        List<Paciente> pacientes = query.getResultList();

        pacientes.forEach(p -> 
            System.out.printf("%-15s %-15s | DNI: %d | Edad: %d años | Sexo: %c\n", 
                p.getNombre(), p.getApellido(), p.getDNI(), p.getEdad(), p.getSexo())
        );
    }

    // 9. Mostrar médicos con cantidad de consultas
    private static void mostrarMedicosConCantidadConsultas(EntityManager em) {
        System.out.println("\n9. MÉDICOS Y CANTIDAD DE CONSULTAS ATENDIDAS:");
        System.out.println("─────────────────────────────────────────────────────────");
        
        TypedQuery<Object[]> query = em.createQuery(
            "SELECT m.nombre, m.apellido, m.especialidad, COUNT(c) " +
            "FROM Medico m LEFT JOIN m.consultas c " +
            "GROUP BY m.id, m.nombre, m.apellido, m.especialidad " +
            "ORDER BY COUNT(c) DESC", 
            Object[].class);
        List<Object[]> resultados = query.getResultList();

        resultados.forEach(r -> 
            System.out.printf("Dr./Dra. %-15s %-15s | Especialidad: %-20s | Consultas: %d\n", 
                r[0], r[1], r[2], r[3])
        );
    }

    // 10. Obtener pacientes con su historia clínica
    private static void obtenerPacientesConHistoriaClinica(EntityManager em) {
        System.out.println("\n10. PACIENTES CON HISTORIA CLÍNICA:");
        System.out.println("─────────────────────────────────────────────────────────");
        
        TypedQuery<Paciente> query = em.createQuery(
            "SELECT p FROM Paciente p LEFT JOIN FETCH p.historiaClinica WHERE p.historiaClinica IS NOT NULL", 
            Paciente.class);
        List<Paciente> pacientes = query.getResultList();

        pacientes.forEach(p -> {
            System.out.printf("\nPaciente: %s %s (DNI: %d)\n", 
                p.getNombre(), p.getApellido(), p.getDNI());
            System.out.printf("Historia Clínica: %s\n", 
                p.getHistoriaClinica().getDescripcion());
        });
    }
}