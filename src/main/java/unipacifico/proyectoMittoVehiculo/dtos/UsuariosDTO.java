package unipacifico.proyectoMittoVehiculo.dtos;

import java.util.Collection;
import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import lombok.*;
import unipacifico.proyectoMittoVehiculo.entitys.Rol;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class UsuariosDTO {

    private Long id;
    private String nombre;
    private String apellido;
    private String email;
    private String password;
    private String login;
    private boolean enabled;
    private Date fechaCreacion;
    private Date fechaModificacion;

    private Collection<Rol> roles;




}
