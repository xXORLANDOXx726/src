package grupo.concesionario.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import grupo.concesionario.entity.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
}
