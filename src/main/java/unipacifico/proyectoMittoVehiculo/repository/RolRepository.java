package unipacifico.proyectoMittoVehiculo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import unipacifico.proyectoMittoVehiculo.entitys.Rol;

@Repository
public interface RolRepository extends JpaRepository <Rol, Long> {
}
