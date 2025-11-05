package proyecto.controlador;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import ch.qos.logback.core.joran.spi.HttpUtil.RequestMethod;
import proyecto.modelos.Usuario;
import proyecto.servicio.UsuarioServicio;
import proyecto.utils.JWTUtils;

@RestController
@RequestMapping("/api/usuarios")
public class usuarioController {
	
	@Autowired
    private UsuarioServicio usuarioServicio;
	
	@Autowired
	private JWTUtils JWTUtils;
	
	@RequestMapping("/api/usuarios")
	public List<Usuario> obtenerUsuario(@RequestHeader(value="Authorization")String token) {
		
		String usuarioId = JWTUtils.getKey(token);
		
		if(usuarioId==null) {
			return new ArrayList<>();
		}
		
		List<Usuario> user = usuarioServicio.obtenerUsuarios();
		return user;
	}
	
	@GetMapping("/cargar")
    public ResponseEntity<List<Usuario>> listarUsuarios(@RequestHeader(value="Authorization")String token) {
		
		String usuarioId = JWTUtils.getKey(token);
		
		if(usuarioId==null) {
			return null;
		}
        List<Usuario> usuarios = usuarioServicio.obtenerUsuarios();
        return ResponseEntity.ok(usuarios);
    }
	@DeleteMapping("/eliminar/{id}")
	public void eliminarUsuario(@RequestHeader(value="Authorization")String token, @PathVariable Long id) {
		
		String usuarioId = JWTUtils.getKey(token);
		
		if(usuarioId==null) {
			return;
		}
		usuarioServicio.eliminarUsuario(id);
	}
	@RequestMapping("/registrar")
	public void registrarUsuario(@RequestBody Usuario usuario) {
		 usuarioServicio.registrarUsuario(usuario);
	}
	
}
