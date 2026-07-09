package festa_planner_api.com.festaplanner.controller;

import festa_planner_api.com.festaplanner.model.Admin;
import festa_planner_api.com.festaplanner.service.AdminService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "http://localhost:4200")
public class AdminController {

    private final AdminService service;

    public AdminController(AdminService service) {
        this.service = service;
    }


    // =====================================================
    // LISTAR TODOS OS ADMINS
    // GET /api/admin
    // =====================================================

    @GetMapping
    public ResponseEntity<List<Admin>> findAll() {
        return ResponseEntity.ok(service.findAll());
    }


    // =====================================================
    // PERFIL DO ADMIN
    // GET /api/admin/perfil
    // =====================================================

    @GetMapping("/perfil")
    public ResponseEntity<Admin> perfil() {
        return ResponseEntity.ok(service.findById(1L));
    }


    // =====================================================
    // DASHBOARD
    // GET /api/admin/dashboard
    // =====================================================

    @GetMapping("/dashboard")
    public ResponseEntity<?> dashboard() {

        return ResponseEntity.ok(new Object() {

            public final double faturamentoMes = 0;
            public final int pedidosMes = 0;
            public final int eventosConfirmados = 0;
            public final int pedidosPendentes = 0;
            public final double variacaoFaturamento = 0;
            public final double variacaoPedidos = 0;

        });
    }


    // =====================================================
    // FATURAMENTO DO DASHBOARD
    // GET /api/admin/dashboard/faturamento
    // =====================================================

    @GetMapping("/dashboard/faturamento")
    public ResponseEntity<?> faturamento() {

        return ResponseEntity.ok(List.of());
    }


    // =====================================================
    // TIPOS DE EVENTOS DO DASHBOARD
    // GET /api/admin/dashboard/por-tipo
    // =====================================================

    @GetMapping("/dashboard/por-tipo")
    public ResponseEntity<?> porTipo() {

        return ResponseEntity.ok(List.of());
    }


    // =====================================================
    // BUSCAR ADMIN POR ID
    // GET /api/admin/{id}
    // =====================================================

    @GetMapping("/{id}")
    public ResponseEntity<Admin> findById(@PathVariable Long id) {

        return ResponseEntity.ok(service.findById(id));
    }


    // =====================================================
    // CADASTRAR ADMIN
    // POST /api/admin
    // =====================================================

    @PostMapping
    public ResponseEntity<Admin> save(@RequestBody Admin admin) {

        return ResponseEntity.ok(service.save(admin));
    }


    // =====================================================
    // ATUALIZAR ADMIN
    // PUT /api/admin/{id}
    // =====================================================

    @PutMapping("/{id}")
    public ResponseEntity<Admin> update(
            @PathVariable Long id,
            @RequestBody Admin admin) {

        return ResponseEntity.ok(service.update(id, admin));
    }


    // =====================================================
    // ATUALIZAR PERFIL
    // PUT /api/admin/perfil
    // =====================================================

    @PutMapping("/perfil")
    public ResponseEntity<Admin> atualizarPerfil(
            @RequestBody Admin admin) {

        return ResponseEntity.ok(service.update(1L, admin));
    }


    // =====================================================
    // DELETAR ADMIN
    // DELETE /api/admin/{id}
    // =====================================================

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {

        service.delete(id);

        return ResponseEntity.noContent().build();
    }

}