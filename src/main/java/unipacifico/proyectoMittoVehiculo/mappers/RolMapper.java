package unipacifico.proyectoMittoVehiculo.mappers;

import unipacifico.proyectoMittoVehiculo.dtos.RolDTO;
import unipacifico.proyectoMittoVehiculo.entitys.Rol;

public class RolMapper {

    public static RolDTO entityToDto(Rol rol){

        return new RolDTO(
                rol.getId(),
                rol.getNombre()
        );
    }

    public static Rol dtoToEntity(RolDTO rolDTO){

        return new Rol(
                rolDTO.getId(),
                rolDTO.getNombre()
        );
    }
}
