package festa_planner_api.com.festaplanner.service;

import festa_planner_api.com.festaplanner.model.Catalogo;
import java.util.List;

public interface CatalogoService {

    List<Catalogo> findAll();

    Catalogo findById(Long id);

    Catalogo save(Catalogo catalogo);

    Catalogo update(Long id, Catalogo catalogo);

    void delete(Long id);
}