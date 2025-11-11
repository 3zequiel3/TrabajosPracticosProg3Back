package TP_Spring_1;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@MappedSuperclass
@Data // Genera Getters, Setters, toString, EqualsAndHashCode
@NoArgsConstructor
@AllArgsConstructor
public abstract class Base {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private Boolean eliminado = false;
    
    public void eliminar() {
        this.eliminado = true;
    }
}