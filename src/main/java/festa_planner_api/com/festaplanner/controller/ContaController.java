package festa_planner_api.com.festaplanner.controller;

import festa_planner_api.com.festaplanner.dto.AlterarSenhaDTO;
import festa_planner_api.com.festaplanner.dto.ClienteDTO;
import festa_planner_api.com.festaplanner.service.ClienteService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/conta")
@CrossOrigin(origins = "http://localhost:4200")
public class ContaController {

    @Autowired
    private ClienteService clienteService;


    // Buscar dados da conta
    @GetMapping("/cliente/{id}")
    public ResponseEntity<ClienteDTO> buscarCliente(@PathVariable Long id) {

        ClienteDTO cliente = clienteService.buscarPorId(id);

        return ResponseEntity.ok(cliente);
    }


    // Atualizar dados do cliente
    @PutMapping("/cliente/{id}")
    public ResponseEntity<ClienteDTO> atualizarConta(
            @PathVariable Long id,
            @RequestBody ClienteDTO dados) {

        ClienteDTO atualizado = clienteService.atualizarDados(id, dados);

        return ResponseEntity.ok(atualizado);
    }


    // Alterar senha
    @PutMapping("/cliente/{id}/senha")
    public ResponseEntity<Void> alterarSenha(
            @PathVariable Long id,
            @RequestBody AlterarSenhaDTO dados) {

        clienteService.alterarSenha(id, dados);

        return ResponseEntity.noContent().build();
    }


    // Buscar orçamentos do cliente
    @GetMapping("/cliente/{id}/orcamentos")
    public ResponseEntity<?> listarOrcamentos(
            @PathVariable Long id) {

        return ResponseEntity.ok().build();
    }

}