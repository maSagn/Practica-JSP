/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.example.demo.DAO;

import com.example.demo.JPA.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author migue
 */
public interface IRepositoryUsuario extends JpaRepository<Usuario, Integer> {
    
}
