package com.example.demo.security;

import java.util.List;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.example.demo.model.Usuario;
import com.example.demo.repository.UsuarioRepository;

@Service 
public class CustomUserDetailsService implements UserDetailsService{
    private final UsuarioRepository usuarioRepository;
    
    public CustomUserDetailsService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Usuario usr=usuarioRepository.findByLogin(username);
        if(usr==null){
            throw new UsernameNotFoundException("Usuario no encontrado: "+username);
        }
        return new User(
            usr.getLogin(),
            usr.getPass(),
            List.of(new SimpleGrantedAuthority("ROLE_USER")));
    }
    
}
