package festa_planner_api.com.festaplanner.service;

import festa_planner_api.com.festaplanner.dto.AlterarSenhaDTO;
import festa_planner_api.com.festaplanner.dto.ClienteDTO;
import festa_planner_api.com.festaplanner.model.Cliente;
import festa_planner_api.com.festaplanner.service.ClienteService;
import festa_planner_api.com.festaplanner.repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class ClienteService {

    @Autowired
    private ClienteRepository clienteRepository;

    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public ClienteDTO buscarPorId(Long id) {
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado"));
        return paraDTO(cliente);
    }

    public ClienteDTO atualizarDados(Long id, ClienteDTO dados) {
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado"));

        cliente.setNome(dados.getNome());
        cliente.setTelefone(dados.getTelefone());
        cliente.setEndereco(dados.getEndereco());
        cliente.setEmail(dados.getEmail());

        Cliente atualizado = clienteRepository.save(cliente);
        return paraDTO(atualizado);
    }

    public void alterarSenha(Long id, AlterarSenhaDTO dados) {
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado"));

        if (!passwordEncoder.matches(dados.getSenhaAtual(), cliente.getSenha())) {
            throw new RuntimeException("Senha atual incorreta");
        }

        cliente.setSenha(passwordEncoder.encode(dados.getNovaSenha()));
        clienteRepository.save(cliente);
    }

    private ClienteDTO paraDTO(Cliente cliente) {
        return new ClienteDTO(
                cliente.getId(),
                cliente.getNome(),
                cliente.getEmail(),
                cliente.getTelefone(),
                cliente.getEndereco(),
                cliente.getDataCadastro()
        );
    }
}