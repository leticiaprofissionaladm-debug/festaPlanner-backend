package festa_planner_api.com.festaplanner.controller;

import festa_planner_api.com.festaplanner.model.Agenda;
import festa_planner_api.com.festaplanner.service.AgendaService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/agenda")
@CrossOrigin(origins = "http://localhost:4200")
public class AgendaController {

    private final AgendaService service;

    public AgendaController(AgendaService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<Agenda>> findAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Agenda> findById(@PathVariable Long id) {
        return ResponseEntity.ok(service.findById(id));
    }

    @PostMapping
    public ResponseEntity<Agenda> save(@RequestBody Agenda agenda) {
        return ResponseEntity.ok(service.save(agenda));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Agenda> update(@PathVariable Long id,
                                         @RequestBody Agenda agenda) {
        return ResponseEntity.ok(service.update(id, agenda));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}