package TP_Spring_1;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true) // Importante al heredar de una clase con @Data
public class Paciente extends Base {

    private String nombre;
    private String apellido;
    private int edad;
    private int DNI;
    private String obraSocial;
    private LocalDate fechaNacimiento;
    private char sexo;

    // Relación 1:1 con HistoriaClinica (inversa)
    @OneToOne(mappedBy = "paciente", cascade = CascadeType.ALL)
    @ToString.Exclude // Evita recursión en el .toString()
    private HistoriaClinica historiaClinica;

    // Relación 1:M con Consulta
    @OneToMany(mappedBy = "paciente", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @ToString.Exclude
    private Set<Consulta> consultas = new HashSet<>();

    // Relación M:M con Medicamento (Paciente es dueña)
    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
        name = "paciente_medicamento",
        joinColumns = @JoinColumn(name = "paciente_id"),
        inverseJoinColumns = @JoinColumn(name = "medicamento_id")
    )
    @ToString.Exclude
    private Set<Medicamento> medicamentos = new HashSet<>();
}