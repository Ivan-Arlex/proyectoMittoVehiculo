package unipacifico.proyectoMittoVehiculo.controllers;


import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import jakarta.validation.Valid;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import unipacifico.proyectoMittoVehiculo.dtos.UsuariosDTO;
import unipacifico.proyectoMittoVehiculo.services.UsuariosService;

@Controller
@RequestMapping("/registro")
public class RegistroUsuarioControlador {


	private final UsuariosService usuarioServicio;

    public RegistroUsuarioControlador(UsuariosService usuarioServicio) {
        this.usuarioServicio = usuarioServicio;
    }

    @ModelAttribute("usuario")
	public UsuariosDTO retornarNuevoUsuarioRegistroDTO() {
		return new UsuariosDTO();
	}

	@GetMapping
	public String mostrarFormularioDeRegistro() {
		return "registro";
	}
	
	@PostMapping
	public String registrarCuentaDeUsuario(@Valid @ModelAttribute("usuariosDto") UsuariosDTO usuariosDto,
                                           BindingResult result, RedirectAttributes flash)
	throws Exception {

		if (result.hasErrors()) {
			return "login";
		}

        String respuesta = usuarioServicio.CreateUser(usuariosDto);

        if(respuesta == null){
            return "login";
        }

        flash.addFlashAttribute("mensaje", respuesta);

		return "redirect:/registro?exito";
		}
}
