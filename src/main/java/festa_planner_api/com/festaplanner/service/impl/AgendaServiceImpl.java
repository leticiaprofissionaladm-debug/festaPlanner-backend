package festa_planner_api.com.festaplanner.service.impl;

import festa_planner_api.com.festaplanner.model.Agenda;
import festa_planner_api.com.festaplanner.repository.AgendaRepository;
import festa_planner_api.com.festaplanner.service.AgendaService;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AgendaServiceImpl implements AgendaService {

    private final AgendaRepository repository;

    public AgendaServiceImpl(AgendaRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Agenda> findAll() {
        return repository.findAll();
    }

    @Override
    public Agenda findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Evento não encontrado."));
    }

    @Override
    public Agenda save(Agenda agenda) {
        return repository.save(agenda);
    }

    @Override
    public Agenda update(Long id, Agenda agenda) {

        Agenda agendaExistente = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Evento não encontrado."));

        agenda.setId(agendaExistente.getId());

        return repository.save(agenda);
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }
}