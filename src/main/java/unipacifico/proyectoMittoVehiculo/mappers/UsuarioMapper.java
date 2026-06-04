package unipacifico.proyectoMittoVehiculo.mappers;

import unipacifico.proyectoMittoVehiculo.dtos.UsuariosDTO;
import unipacifico.proyectoMittoVehiculo.entitys.Usuarios;

public class UsuarioMapper {

    public static UsuariosDTO entityToDTo(Usuarios usuario){

        return new UsuariosDTO(
                usuario.getId(),
                usuario.getNombre(),
                usuario.getApellido(),
                usuario.getEmail(),
                usuario.getPassword(),
                usuario.getLogin(),
                usuario.isEnabled(),
                usuario.getFechaCreacion(),
                usuario.getFechaModificacion(),
                usuario.getRoles()
        );

    }

    public static Usuarios dtoToEntity(UsuariosDTO usuariosDTO){

        return new Usuarios(
                usuariosDTO.getId(),
                usuariosDTO.getNombre(),
                usuariosDTO.getApellido(),
                usuariosDTO.getEmail(),
                usuariosDTO.getPassword(),
                usuariosDTO.getLogin(),
                usuariosDTO.isEnabled(),
                usuariosDTO.getFechaCreacion(),
                usuariosDTO.getFechaModificacion(),
                usuariosDTO.getRoles()
        );
    }


}
