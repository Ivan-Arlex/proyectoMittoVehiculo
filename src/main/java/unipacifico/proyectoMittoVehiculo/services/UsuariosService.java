package unipacifico.proyectoMittoVehiculo.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import unipacifico.proyectoMittoVehiculo.dtos.UsuariosDTO;
import unipacifico.proyectoMittoVehiculo.entitys.Usuarios;
import unipacifico.proyectoMittoVehiculo.mappers.UsuarioMapper;
import unipacifico.proyectoMittoVehiculo.repository.UsuarioRepository;

@Service
public class UsuariosService {

    @Autowired
    UsuarioRepository usuarioRepository;

    @Autowired
    PasswordEncoder passwordEncoder;

    public String CreateUser(UsuariosDTO usuarioDTO){
        if(usuarioDTO == null){
            return null;
        }

        if (usuarioRepository.existsByLogin(usuarioDTO.getLogin())) {
            return "Error: El nombre de usuario '" + usuarioDTO.getLogin() +
                    "' ya se encuentra registrado.";
        }

        if (usuarioRepository.existsByEmail(usuarioDTO.getEmail())) {
            return "Error: El emai '" + usuarioDTO.getEmail() +
                    "' ya se encuentra registrado.";
        }

        Usuarios usuarios = UsuarioMapper.dtoToEntity(usuarioDTO);
        usuarios.setEnabled(true);
        usuarios.setPassword(passwordEncoder.encode(usuarioDTO.getPassword()));
        Usuarios exito = usuarioRepository.save(usuarios);

        return "El usuario: "+exito.getLogin()+" fue creado de manera exitosa";
    }

}
