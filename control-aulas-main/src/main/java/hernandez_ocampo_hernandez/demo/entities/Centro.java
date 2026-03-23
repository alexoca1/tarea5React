package hernandez_ocampo_hernandez.demo.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name="centros")
@Entity
public class Centro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombre;
    private String localidad;


    @OneToMany(mappedBy = "centro", cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    private List<Aula> aulas;

}
