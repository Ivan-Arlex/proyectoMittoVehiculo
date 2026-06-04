package unipacifico.proyectoMittoVehiculo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import unipacifico.proyectoMittoVehiculo.entitys.Usuarios;

import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository <Usuarios, Long> {

    Optional<Usuarios> findByLogin(String Login);
    boolean existsByLogin(String Login);
    boolean existsByEmail(String email);
}
