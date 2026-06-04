package unipacifico.proyectoMittoVehiculo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.query.Procedure;
import org.springframework.stereotype.Repository;
import unipacifico.proyectoMittoVehiculo.entitys.Producto;
import unipacifico.proyectoMittoVehiculo.entitys.Usuarios;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductoRepository extends JpaRepository <Producto, Long> {

    @Procedure(procedureName = "listado_productos")
    List<Producto> obtenerDatosReporte(String codigoProducto);
}
