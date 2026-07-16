package festa_planner_api.com.festaplanner.controller;

import festa_planner_api.com.festaplanner.model.Orcamento;
import festa_planner_api.com.festaplanner.service.OrcamentoService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orcamentos")
@CrossOrigin(origins = "http://localhost:4200")
public class OrcamentoController {

    private final OrcamentoService service;

    public OrcamentoController(OrcamentoService service) {
        this.service = service;
    }

    @GetMapping("/cliente/{email}")
    public ResponseEntity<List<Orcamento>> buscarPorEmail(@PathVariable String email) {
        return ResponseEntity.ok(service.buscarPorEmail(email));
    }
    @GetMapping
    public ResponseEntity<List<Orcamento>> findAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Orcamento> findById(@PathVariable Long id) {
        return ResponseEntity.ok(service.findById(id));
    }

    @PostMapping
    public ResponseEntity<Orcamento> save(@RequestBody Orcamento orcamento) {
        return ResponseEntity.ok(service.save(orcamento));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Orcamento> update(@PathVariable Long id, @RequestBody Orcamento orcamento) {
        return ResponseEntity.ok(service.update(id, orcamento));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
