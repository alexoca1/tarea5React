package hernandez_ocampo_hernandez.demo.controller;

import hernandez_ocampo_hernandez.demo.entities.Aula;
import hernandez_ocampo_hernandez.demo.entities.Centro;
import hernandez_ocampo_hernandez.demo.repositories.AulaRepository;
import hernandez_ocampo_hernandez.demo.repositories.CentroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
@CrossOrigin(origins = "*")
@RestController
public class CentrosController {
    @Autowired
    private CentroRepository centroRepository;

    @Autowired
    private AulaRepository aulaRepository;

    @GetMapping("/centros")
   public ResponseEntity<List<Centro>> findAllcentros() {
    return ResponseEntity.ok(centroRepository.findAll());
    }
    @GetMapping("/centros/{id}")
    public ResponseEntity<Centro> findCentro(@PathVariable Long id){
        return centroRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping("/centros")
    public ResponseEntity<Centro> createCentro(@RequestBody Centro centro){
        return ResponseEntity.status(201).body(centroRepository.save(centro));
    }
    @PutMapping("/centros/{id}")
    public ResponseEntity<Centro> updateCentro(@RequestBody Centro centroNuevo, @PathVariable Long id){
        return centroRepository.findById(id).
                map(centro -> { centro.setAulas(centroNuevo.getAulas());
                    centro.setLocalidad(centroNuevo.getLocalidad());
                    centro.setNombre(centroNuevo.getNombre()); return ResponseEntity.ok(centroRepository.save(centro));})
                .orElseGet(() -> ResponseEntity.notFound().build());

    }
    @DeleteMapping("/centros/{id}")
    public ResponseEntity<Object> deleteCentro(@PathVariable Long id) {
        Optional<Centro> centroOpt = centroRepository.findById(id);

        if (centroOpt.isPresent()) {
            Centro centro = centroOpt.get();

                        for (Aula aula : centro.getAulas()) {
                aula.setCentro(null);
                aulaRepository.save(aula);
            }

            centroRepository.delete(centro);
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping("/centros/{centroId}/aulas/{aulaId}")
    public ResponseEntity<Centro> addAulaToCentro(@PathVariable Long centroId, @PathVariable Long aulaId) {
        Optional<Centro> centroOpt = centroRepository.findById(centroId);
        Optional<Aula> aulaOpt = aulaRepository.findById(aulaId);

        if (centroOpt.isPresent() && aulaOpt.isPresent()) {
            Centro centro = centroOpt.get();
            Aula aula = aulaOpt.get();

            aula.setCentro(centro);
            centro.getAulas().add(aula);

            centroRepository.save(centro);
            aulaRepository.save(aula);

            return ResponseEntity.ok(centro);
        }

        return ResponseEntity.notFound().build();
    }
    @DeleteMapping("/centros/{centroId}/aulas/{aulaId}")
    public ResponseEntity<Centro> removeEmpleadoFromDepartamento(@PathVariable Long centroId, @PathVariable Long aulaId) {
        Optional<Centro> centroOpt = centroRepository.findById(centroId);
        Optional<Aula> aulaOpt = aulaRepository.findById(aulaId);

        if (centroOpt.isPresent() && aulaOpt.isPresent()) {
            Centro centro = centroOpt.get();
            Aula aula = aulaOpt.get();

            if (aula.getCentro() != null && aula.getCentro().getId().equals(centroId)) {
                aula.setCentro(null);
                centro.getAulas().remove(aula);

                aulaRepository.save(aula);
                centroRepository.save(centro);

                return ResponseEntity.ok(centro);
            }
        }

        return ResponseEntity.notFound().build();
    }
}
