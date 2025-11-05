package proyecto.configuracion;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

	    @Bean
	    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
	        http
	            .csrf(csrf -> csrf.disable()) // Desactivar CSRF solo si estás haciendo pruebas o usás frontend separado
	            .authorizeHttpRequests(auth -> auth
	                .requestMatchers("/", "/login.html","/api/login", "/index.html","/usuarios.html","/registrar.html", "/css/**", "/js/**","/api/usuarios/**").permitAll() // rutas públicas
	                .anyRequest().authenticated() // todo lo demás requiere autenticación
	            )
	            .logout(logout -> logout.permitAll());

	        return http.build();
	    }
	}
    
