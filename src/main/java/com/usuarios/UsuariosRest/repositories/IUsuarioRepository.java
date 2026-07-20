/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.usuarios.UsuariosRest.repositories;

import com.usuarios.UsuariosRest.models.UsuarioModel;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author Villacura
 */
public interface IUsuarioRepository extends JpaRepository<UsuarioModel,Long>{

}
