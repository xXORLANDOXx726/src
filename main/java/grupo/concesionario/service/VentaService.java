package grupo.concesionario.service;

import org.springframework.stereotype.Service;
import grupo.concesionario.entity.Venta;
import grupo.concesionario.repository.VentaRepository;

import java.util.List;
import java.util.Optional;

@Service
public class VentaService {
    private final VentaRepository repo;
    public VentaService(VentaRepository repo) { this.repo = repo; }

    public List<Venta> findAll() { return repo.findAll(); }
    public Optional<Venta> findById(Long id) { return repo.findById(id); }
    public Venta save(Venta v) { return repo.save(v); }
    public void delete(Long id) { repo.deleteById(id); }
}
