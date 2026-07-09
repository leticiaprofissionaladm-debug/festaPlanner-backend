package festa_planner_api.com.festaplanner.service;

import festa_planner_api.com.festaplanner.model.Agenda;
import java.util.List;

public interface AgendaService {

    List<Agenda> findAll();

    Agenda findById(Long id);

    Agenda save(Agenda agenda);

    Agenda update(Long id, Agenda agenda);

    void delete(Long id);

}