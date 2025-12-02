package com.mycompany.ejercitopruebafinal.Config;
import com.mycompany.ejercitopruebafinal.DAO.UsuarioDAO;
import com.mycompany.ejercitopruebafinal.Entidades.Usuario;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    private final UsuarioDAO usuarioDao = new UsuarioDAO(); // Instanciamos tu DAO

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {

        // 1. Llamamos a tu DAO para buscar el usuario por Email
        Usuario usuario = usuarioDao.buscarPorEmail(email);

        if (usuario == null) {
            throw new UsernameNotFoundException("Usuario no encontrado: " + email);
        }

        // 2. Convertimos TU objeto Usuario al objeto UserDetails de Spring
        // Aquí Spring tomará el hash de la BD y lo comparará con lo que ingresó el usuario
        return User.builder()
                .username(usuario.getEmail())
                .password(usuario.getContrasenia()) // DEBE SER EL HASH (BCrypt)
                .roles(usuario.getTipoUser())       // Ej: "SOLDADO", "OFICIAL"
                .build();
    }
}