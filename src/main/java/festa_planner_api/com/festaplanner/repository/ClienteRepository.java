package festa_planner_api.com.festaplanner.repository;


import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import festa_planner_api.com.festaplanner.model.Cliente;
	public interface ClienteRepository extends JpaRepository<Cliente, Long> {
	    Optional<Cliente> findByEmail(String email);
	    boolean existsByEmail(String email);
	}


