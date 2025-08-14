/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package EjercicioPractico2_KendallGonzalez.demo.service;

import EjercicioPractico2_KendallGonzalez.demo.domain.Usuario;
//import org.springframework.boot.autoconfigure.security.SecurityProperties;
//import org.springframework.boot.autoconfigure.security.SecurityProperties;

/**
 *
 * @author HP
 */
public interface UsuarioService {

    //public static SecurityProperties.User getAuthenticatedUser();

    //public static SecurityProperties.User getAuthenticatedUser();

    public void delete(Long idUsuario);

    public Usuario getUsuario(Long idUsuario);

    public void save(Usuario usuario);

    public Object getUsuarios();
    
}
