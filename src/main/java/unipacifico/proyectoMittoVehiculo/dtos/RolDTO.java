package unipacifico.proyectoMittoVehiculo.dtos;
import java.util.Collection;
import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import unipacifico.proyectoMittoVehiculo.entitys.Rol;
 
@NoArgsConstructor
@AllArgsConstructor
public class RolDTO {

private Long id;
private String nombre;


    public Long getId() {
        return this.id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return this.nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }


}
