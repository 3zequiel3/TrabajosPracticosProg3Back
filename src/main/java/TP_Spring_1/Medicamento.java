package TP_Spring_1;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToMany;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.HashSet;
import java.util.Set;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class Medicamento extends Base {

    private String nombre;
    private String droga;
    private int pesoEnGramos;

    // Relación M:M con Paciente (lado inverso)
    @ManyToMany(mappedBy = "medicamentos")
    @ToString.Exclude // Evita recursión
    private Set<Paciente> pacientes = new HashSet<>();
}