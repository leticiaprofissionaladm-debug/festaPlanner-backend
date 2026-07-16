package festa_planner_api.com.festaplanner.service;

import festa_planner_api.com.festaplanner.model.Orcamento;
import java.util.List;

public interface OrcamentoService {

    List<Orcamento> findAll();

    Orcamento findById(Long id);

    Orcamento save(Orcamento orcamento);

    Orcamento update(Long id, Orcamento orcamento);

    void delete(Long id);

    List<Orcamento> buscarPorEmail(String email);

}