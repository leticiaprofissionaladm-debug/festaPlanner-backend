package festa_planner_api.com.festaplanner.controller;

import festa_planner_api.com.festaplanner.dto.AlterarSenhaDTO;
import festa_planner_api.com.festaplanner.dto.ClienteDTO;
import festa_planner_api.com.festaplanner.service.ClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/clientes")
@CrossOrigin(origins = "http://localhost:4200")
public class ClienteController {

    @Autowired
    private ClienteService clienteService;

    @GetMapping("/{id}")
    public ResponseEntity<ClienteDTO> buscarConta(@PathVariable Long id) {
        return ResponseEntity.ok(clienteService.buscarPorId(id));
    }
    @GetMapping("/{id}/orcamentos")
    public ResponseEntity<?> listarOrcamentos(@PathVariable Long id) {
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<ClienteDTO> atualizarConta(@PathVariable Long id, @RequestBody ClienteDTO dados) {
        return ResponseEntity.ok(clienteService.atualizarDados(id, dados));
    }

    @PutMapping("/{id}/senha")
    public ResponseEntity<Void> alterarSenha(@PathVariable Long id, @RequestBody AlterarSenhaDTO dados) {
        clienteService.alterarSenha(id, dados);
        return ResponseEntity.noContent().build();
    }

    // Ligue este endpoint ao seu OrcamentoRepository/Service já existente,
    // filtrando por clienteId. Exemplo:
    //
    // @GetMapping("/{id}/orcamentos")
    // public ResponseEntity<List<OrcamentoResumoDTO>> listarOrcamentos(@PathVariable Long id) {
    //     return ResponseEntity.ok(orcamentoService.listarPorCliente(id));
    // }
}
