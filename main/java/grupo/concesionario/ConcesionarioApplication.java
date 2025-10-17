package grupo.concesionario;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import grupo.concesionario.entity.*;
import grupo.concesionario.repository.*;

import java.time.LocalDate;

@SpringBootApplication
public class ConcesionarioApplication {

    public static void main(String[] args) {
        SpringApplication.run(ConcesionarioApplication.class, args);
    }

    // Datos de ejemplo (estos se insertan también por data.sql)
    @Bean
    CommandLineRunner initData(VehiculoRepository vehRepo, ClienteRepository cliRepo, VentaRepository ventaRepo) {
        return args -> {
            if (vehRepo.count() == 0) {
                Vehiculo v1 = new Vehiculo(null, "Kawasaki", "Z1000", 2020, 45000.0);
                Vehiculo v2 = new Vehiculo(null, "Yamaha", "R1", 2019, 42000.0);
                vehRepo.save(v1);
                vehRepo.save(v2);

                Cliente c1 = new Cliente(null, "Juan Pérez", "juan@example.com", "3001112222");
                Cliente c2 = new Cliente(null, "María Gómez", "maria@example.com", "3003334444");
                cliRepo.save(c1);
                cliRepo.save(c2);

                Venta venta = new Venta(null, v1, c1, LocalDate.now(), v1.getPrecio());
                ventaRepo.save(venta);
            }
        };
    }
}
