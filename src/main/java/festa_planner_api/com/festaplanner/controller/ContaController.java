package festa_planner_api.com.festaplanner.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;




import festa_planner_api.com.festaplanner.dto.AlterarSenhaDTO;
import festa_planner_api.com.festaplanner.dto.ClienteDTO;
import festa_planner_api.com.festaplanner.model.Orcamento;
import festa_planner_api.com.festaplanner.service.ClienteService;

@RestController
@RequestMapping("/api/conta")
@CrossOrigin(origins = "http://localhost:4200")
public class ContaController {

    @Autowired
    private ClienteService clienteService; // Injetando o seu ClienteService!

    // GET: /api/conta/cliente/{id}
    @GetMapping("/cliente/{id}")
    public ResponseEntity<?> buscarCliente(@PathVariable Long id) {
        try {
            ClienteDTO cliente = clienteService.buscarPorId(id);
            return ResponseEntity.ok(cliente);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("{\"message\": \"" + e.getMessage() + "\"}");
        }
    }

    // GET: /api/conta/cliente/{id}/orcamentos
    @GetMapping("/cliente/{id}/orcamentos")
    public ResponseEntity<List<Orcamento>> listarOrcamentos(@PathVariable Long id) {
        // Se ainda não tiver busca no banco, retorna lista vazia provisória
        return ResponseEntity.ok(List.of());
    }

    // PUT: /api/conta/cliente/{id}
    @PutMapping("/cliente/{id}")
    public ResponseEntity<?> atualizarConta(@PathVariable Long id, @RequestBody ClienteDTO dados) {
        try {
            ClienteDTO clienteAtualizado = clienteService.atualizarDados(id, dados);
            return ResponseEntity.ok(clienteAtualizado);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest()
                    .body("{\"message\": \"" + e.getMessage() + "\"}");
        }
    }

    // PUT: /api/conta/cliente/{id}/senha
    @PutMapping("/cliente/{id}/senha")
    public ResponseEntity<?> alterarSenha(@PathVariable Long id, @RequestBody AlterarSenhaDTO dadosSenha) {
        try {
            clienteService.alterarSenha(id, dadosSenha);
            return ResponseEntity.noContent().build(); // Retorna HTTP 204 no sucesso
        } catch (RuntimeException e) {
            // Captura "Senha atual incorreta" ou "Cliente não encontrado" e envia para o Angular
            return ResponseEntity.badRequest()
                    .body("{\"message\": \"" + e.getMessage() + "\"}");
        }
    }
}