package festa_planner_api.com.festaplanner.service.impl;

import festa_planner_api.com.festaplanner.model.Catalogo;
import festa_planner_api.com.festaplanner.repository.CatalogoRepository;
import festa_planner_api.com.festaplanner.service.CatalogoService;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CatalogoServiceImpl implements CatalogoService {

    private final CatalogoRepository repository;

    public CatalogoServiceImpl(CatalogoRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Catalogo> findAll() {
        return repository.findAll();
    }

    @Override
    public Catalogo findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Item do catálogo não encontrado."));
    }

    @Override
    public Catalogo save(Catalogo catalogo) {
        return repository.save(catalogo);
    }

    @Override
    public Catalogo update(Long id, Catalogo catalogo) {

        Catalogo catalogoExistente = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Item do catálogo não encontrado."));

        catalogo.setId(catalogoExistente.getId());

        return repository.save(catalogo);
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }
}