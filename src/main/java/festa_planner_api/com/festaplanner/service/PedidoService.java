package festa_planner_api.com.festaplanner.service;

import festa_planner_api.com.festaplanner.model.Pedido;
import java.util.List;

public interface PedidoService {

    List<Pedido> findAll();

    Pedido findById(Long id);

    Pedido save(Pedido pedido);

    Pedido update(Long id, Pedido pedido);

    void delete(Long id);
}