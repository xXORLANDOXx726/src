package grupo.concesionario.service;

import org.springframework.stereotype.Service;
import grupo.concesionario.entity.Vehiculo;
import grupo.concesionario.repository.VehiculoRepository;

import java.util.List;
import java.util.Optional;

@Service
public class VehiculoService {
    private final VehiculoRepository repo;
    public VehiculoService(VehiculoRepository repo) { this.repo = repo; }

    public List<Vehiculo> findAll() { return repo.findAll(); }
    public Optional<Vehiculo> findById(Long id) { return repo.findById(id); }
    public Vehiculo save(Vehiculo v) { return repo.save(v); }
    public void delete(Long id) { repo.deleteById(id); }
}
