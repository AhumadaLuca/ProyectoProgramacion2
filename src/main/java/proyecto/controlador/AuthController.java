package proyecto.controlador;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import proyecto.modelos.Usuario;
import proyecto.servicio.UsuarioServicio;
import proyecto.utils.JWTUtils;

@RestController
public class AuthController {
	
	@Autowired
	private UsuarioServicio usuarioServicio;
	
	@Autowired
	private JWTUtils JWTUtils;
	
	@PostMapping("/api/login")
	public ResponseEntity<String> login(@RequestBody Usuario usuario) {

	    Optional<Usuario> usuarioLogin = usuarioServicio.obtenerUsuarioPorCredenciales(usuario);

	    if (usuarioLogin.isPresent()) {

	        Usuario user = usuarioLogin.get();

	        String tokenJwt = JWTUtils.create(String.valueOf(user.getId()), user.getCorreo());

	        return ResponseEntity.ok(tokenJwt);

	    } else {
	        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("ERROR: Credenciales inválidas");
	    }
	}

}
