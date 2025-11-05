package proyecto.servicio;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import de.mkammerer.argon2.Argon2;
import de.mkammerer.argon2.Argon2Factory;
import proyecto.modelos.Usuario;
import proyecto.repositorio.UsuarioRepository;

@Service
public class UsuarioServicio {
	
	@Autowired
    private UsuarioRepository usuarioRepository;
	
	public List<Usuario> obtenerUsuarios() {
        return usuarioRepository.findAll();
    }
	
	public void eliminarUsuario(Long id) {
        usuarioRepository.deleteById(id);
    }
	public void registrarUsuario(Usuario usuario) {
		
		Argon2 argon2=Argon2Factory.create(Argon2Factory.Argon2Types.ARGON2id);
		String hash=argon2.hash(1, 1024, 1, usuario.getContrasena());
		usuario.setContrasena(hash);
		
		usuarioRepository.save(usuario);
	}
	public Optional<Usuario> obtenerUsuarioPorCredenciales(Usuario usuario) {
		
		Optional<Usuario> usuarioRevisar = usuarioRepository.findByCorreo(usuario.getCorreo());
		
		if (usuarioRevisar.isEmpty()) {
	        return null;
	    }
		
		Usuario usuarioDb = usuarioRevisar.get();
		Argon2 argon2 = Argon2Factory.create(Argon2Factory.Argon2Types.ARGON2id);
		if(argon2.verify(usuarioDb.getContrasena(), usuario.getContrasena())) {
			return usuarioRevisar;
		}
		
		return null;
	}

}
