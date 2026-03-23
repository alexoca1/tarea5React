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
public class AulasController {

    @Autowired
    AulaRepository aulaRepository;
    @Autowired
    CentroRepository centroRepository;

    @GetMapping("/aulas")
    public ResponseEntity<List<Aula>> findAllAulas() {
        return ResponseEntity.ok(aulaRepository.findAll());
    }

    @GetMapping("/aulas/{id}")
    public ResponseEntity<Aula> findAula(@PathVariable Long id) {
        return aulaRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/aulas/{id}")
    public ResponseEntity<Object> deleteAula(@PathVariable Long id) {
        return aulaRepository.findById(id)
                .map(aula -> {
                    aulaRepository.deleteById(id);
                    return ResponseEntity.noContent().build();
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping("/aulas")
    public ResponseEntity<Aula> createAula(@RequestBody Aula aula) {
        if (aula.getCentro() != null && aula.getCentro().getId() != null) {
            Optional<Centro> centroOpt = centroRepository.findById(aula.getCentro().getId());
            if (centroOpt.isPresent()) {
                aula.setCentro(centroOpt.get());
            } else {
                return ResponseEntity.notFound().build();
            }
        }
        Aula savedAula = aulaRepository.save(aula);
        return ResponseEntity.status(201).body(savedAula);
    }

    @PutMapping("/aulas/{id}")
    public ResponseEntity<Aula> updateAula(@RequestBody Aula aulaNueva, @PathVariable Long id) {
        Optional<Aula> aula = aulaRepository.findById(id);
        if (aula.isPresent()) {
            aula.get().setNumeroAula(aulaNueva.getNumeroAula());
            aula.get().setEsAulaOrdenadores(aulaNueva.isEsAulaOrdenadores());
            aula.get().setComentarios(aulaNueva.getComentarios());
            aula.get().setCentro(aulaNueva.getCentro());
            aula.get().setFechaModificacion(aulaNueva.getFechaModificacion());
            aulaRepository.save(aula.get());
            return ResponseEntity.ok(aula.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // OPCIONAL 1: endpoint PATCH para incrementar el contador de usos
    @PatchMapping("/aulas/{id}/contador")
    public ResponseEntity<Aula> incrementarContador(@PathVariable Long id) {
        return aulaRepository.findById(id)
                .map(aula -> {
                    aula.setContador(aula.getContador() + 1);
                    aulaRepository.save(aula);
                    return ResponseEntity.ok(aula);
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}