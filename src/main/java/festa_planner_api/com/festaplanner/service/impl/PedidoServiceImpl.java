package festa_planner_api.com.festaplanner.service.impl;

import festa_planner_api.com.festaplanner.model.Pedido;
import festa_planner_api.com.festaplanner.repository.PedidoRepository;
import festa_planner_api.com.festaplanner.service.PedidoService;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PedidoServiceImpl implements PedidoService {

    private final PedidoRepository repository;

    public PedidoServiceImpl(PedidoRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Pedido> findAll() {
        return repository.findAll();
    }

    @Override
    public Pedido findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pedido não encontrado."));
    }

    @Override
    public Pedido save(Pedido pedido) {
        return repository.save(pedido);
    }

    @Override
    public Pedido update(Long id, Pedido pedido) {

        Pedido pedidoExistente = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pedido não encontrado."));

        pedido.setId(pedidoExistente.getId());

        return repository.save(pedido);
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }
}