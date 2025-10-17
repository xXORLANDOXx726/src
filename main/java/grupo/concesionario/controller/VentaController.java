package grupo.concesionario.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import grupo.concesionario.entity.Venta;
import grupo.concesionario.entity.Vehiculo;
import grupo.concesionario.entity.Cliente;
import grupo.concesionario.repository.VehiculoRepository;
import grupo.concesionario.repository.ClienteRepository;
import grupo.concesionario.service.VentaService;

import java.util.List;

@RestController
@RequestMapping("/api/ventas")
public class VentaController {
    private final VentaService service;
    private final VehiculoRepository vehRepo;
    private final ClienteRepository cliRepo;

    public VentaController(VentaService service, VehiculoRepository vehRepo, ClienteRepository cliRepo) {
        this.service = service;
        this.vehRepo = vehRepo;
        this.cliRepo = cliRepo;
    }

    @GetMapping
    public List<Venta> all() { return service.findAll(); }

    @GetMapping("/{id}")
    public ResponseEntity<Venta> getOne(@PathVariable Long id) {
        return service.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Crea venta recibiendo ids
    @PostMapping
    public ResponseEntity<?> create(@RequestParam Long vehiculoId, @RequestParam Long clienteId) {
        Vehiculo v = vehRepo.findById(vehiculoId).orElse(null);
        Cliente c = cliRepo.findById(clienteId).orElse(null);
        if (v == null || c == null) {
            return ResponseEntity.badRequest().body("vehiculo o cliente no encontrado");
        }
        Venta venta = new Venta();
        venta.setVehiculo(v);
        venta.setCliente(c);
        venta.setFecha(java.time.LocalDate.now());
        venta.setTotal(v.getPrecio());
        return ResponseEntity.ok(service.save(venta));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
