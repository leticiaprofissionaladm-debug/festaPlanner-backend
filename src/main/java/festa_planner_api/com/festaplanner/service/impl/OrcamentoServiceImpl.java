package festa_planner_api.com.festaplanner.service.impl;

import festa_planner_api.com.festaplanner.model.Orcamento;
import festa_planner_api.com.festaplanner.repository.OrcamentoRepository;
import festa_planner_api.com.festaplanner.service.OrcamentoService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrcamentoServiceImpl implements OrcamentoService {

    private final OrcamentoRepository repository;

    public OrcamentoServiceImpl(OrcamentoRepository repository) {
        this.repository = repository;
    }
    @Override
    public List<Orcamento> buscarPorEmail(String email) {
        return repository.findByEmailCliente(email);
    }
    @Override
    public List<Orcamento> findAll() {
        return repository.findAll();
    }

    @Override
    public Orcamento findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Orçamento não encontrado"));
    }

    @Override
    public Orcamento save(Orcamento orcamento) {
        return repository.save(orcamento);
    }

    @Override
    public Orcamento update(Long id, Orcamento orcamento) {

        Orcamento orcamentoExistente = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Orçamento não encontrado"));

        orcamento.setId(orcamentoExistente.getId());

        return repository.save(orcamento);
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }
}