package unipacifico.proyectoMittoVehiculo.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import unipacifico.proyectoMittoVehiculo.entitys.Usuarios;
import unipacifico.proyectoMittoVehiculo.repository.RolRepository;
import unipacifico.proyectoMittoVehiculo.repository.UsuarioRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserDetailServiceImpl implements UserDetailsService {

    @Autowired
    UsuarioRepository usuarioRepository;

    @Autowired
    RolRepository rolRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        Usuarios usuarioEntity = usuarioRepository.findByLogin(username)
                .orElseThrow(()-> new UsernameNotFoundException("El usuario "+username+" no fue encontrado.") );

        List<SimpleGrantedAuthority> authorityList = usuarioEntity.getRoles().stream()
                .map(rol -> new SimpleGrantedAuthority("ROLE_"+rol.getNombre()))
                .collect(Collectors.toList());

return new User(
        usuarioEntity.getLogin(),
        usuarioEntity.getPassword(),
        usuarioEntity.isEnabled(),
        true,
        true,
        true,
        authorityList);
    }
}
