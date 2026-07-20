/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.usuarios.UsuariosRest.services;
import com.usuarios.UsuariosRest.models.UsuarioModel;
import com.usuarios.UsuariosRest.repositories.IUsuarioRepository;
import java.util.ArrayList;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


/**
 *
 * @author Villacura
 */
@Service
public class UsuarioService {
    @Autowired
    IUsuarioRepository usuarioRepository;


    public ArrayList<UsuarioModel> getUsuarios(){
        return (ArrayList<UsuarioModel>)  usuarioRepository.findAll();
    }



    public UsuarioModel saveUsuario(UsuarioModel usuario){
        return usuarioRepository.save(usuario);
    }

    public Optional<UsuarioModel> getbyId(Long id){
        return usuarioRepository.findById(id);
    }


        public UsuarioModel updateById(UsuarioModel request , Long id) {
        Optional<UsuarioModel> optionalUsuario = usuarioRepository.findById(id);

        if (optionalUsuario.isPresent()) {
            UsuarioModel usuario = optionalUsuario.get();
            usuario.setRut(request.getRut());
            usuario.setNombre(request.getNombre());
            usuario.setApellido(request.getApellido());
            usuario.setEmail(request.getEmail());
            usuario.setTelefono(request.getTelefono());
            usuario.setDireccion(request.getDireccion());

            // Guardar los cambios en la base de datos
            usuarioRepository.save(usuario);

            return usuario;
        } else {
            throw new UserNotFoundException("El usuario que intenta editar no existe con el id " + id);
        }
    }


    public void deleteUsuario(Long id) {
        Optional<UsuarioModel> optionalUsuario = usuarioRepository.findById(id);

        if (optionalUsuario.isPresent()) {
            try {
                usuarioRepository.deleteById(id);
            } catch (Exception e) {
                // Manejar cualquier excepción lanzada durante la eliminación
                throw new RuntimeException("El usuario que intenta eliminar no existe con el id " + id);
            }
        } else {
            throw new UserNotFoundException("El usuario que intenta eliminar no existe con el id " + id);
        }
    }


    public class UserNotFoundException extends RuntimeException {
        public UserNotFoundException(String message) {
            super(message);
        }
    }



}
