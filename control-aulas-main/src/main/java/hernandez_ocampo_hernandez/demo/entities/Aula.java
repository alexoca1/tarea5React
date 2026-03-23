package hernandez_ocampo_hernandez.demo.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDate;

@EntityListeners(AuditingEntityListener.class)
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name="aulas")
@Entity
public class Aula {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private int numeroAula;
    private boolean esAulaOrdenadores;
    private String comentarios;

    // OPCIONAL 1: contador de usos del aula
    private int contador = 0;

    @CreatedDate
    @Column(updatable = false)
    private LocalDate fechaAlta;

    @LastModifiedDate
    private LocalDate fechaModificacion;

    //@JsonIgnore
    @ManyToOne(optional = true)
    @JoinColumn(name = "centro_id", nullable = true)
    @JsonIgnoreProperties({"aulas","nombre","localidad"})
    private Centro centro;



}
