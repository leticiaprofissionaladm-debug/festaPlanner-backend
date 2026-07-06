package festa_planner_api.com.festaplanner.controller;

import festa_planner_api.com.festaplanner.model.Catalogo;
import festa_planner_api.com.festaplanner.service.CatalogoService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/catalogos")
@CrossOrigin(origins = "http://localhost:4200")
public class CatalogoController {

    private final CatalogoService service;

    public CatalogoController(CatalogoService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<Catalogo>> findAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Catalogo> findById(@PathVariable Long id) {
        return ResponseEntity.ok(service.findById(id));
    }

    @PostMapping
    public ResponseEntity<Catalogo> save(@RequestBody Catalogo catalogo) {
        return ResponseEntity.ok(service.save(catalogo));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Catalogo> update(@PathVariable Long id, @RequestBody Catalogo catalogo) {
        return ResponseEntity.ok(service.update(id, catalogo));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}