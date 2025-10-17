package grupo.concesionario.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import grupo.concesionario.entity.Vehiculo;

public interface VehiculoRepository extends JpaRepository<Vehiculo, Long> {
}
