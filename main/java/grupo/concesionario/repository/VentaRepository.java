package grupo.concesionario.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import grupo.concesionario.entity.Venta;

public interface VentaRepository extends JpaRepository<Venta, Long> {
}
