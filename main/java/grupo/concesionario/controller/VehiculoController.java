package grupo.concesionario.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import grupo.concesionario.entity.Vehiculo;
import grupo.concesionario.service.VehiculoService;

import java.util.List;

@RestController
@RequestMapping("/api/vehiculos")
public class VehiculoController {
    private final VehiculoService service;
    public VehiculoController(VehiculoService service) { this.service = service; }

    @GetMapping
    public List<Vehiculo> all() { return service.findAll(); }

    @GetMapping("/{id}")
    public ResponseEntity<Vehiculo> getOne(@PathVariable Long id) {
        return service.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Vehiculo create(@RequestBody Vehiculo v) { return service.save(v); }

    @PutMapping("/{id}")
    public ResponseEntity<Vehiculo> update(@PathVariable Long id, @RequestBody Vehiculo v) {
        return service.findById(id).map(existing -> {
            existing.setMarca(v.getMarca());
            existing.setModelo(v.getModelo());
            existing.setAnio(v.getAnio());
            existing.setPrecio(v.getPrecio());
            return ResponseEntity.ok(service.save(existing));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
