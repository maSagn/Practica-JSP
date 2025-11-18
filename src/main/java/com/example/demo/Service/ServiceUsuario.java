
package com.example.demo.Service;

import com.example.demo.DAO.IRepositoryUsuario;
import com.example.demo.JPA.Result;
import com.example.demo.JPA.Usuario;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ServiceUsuario {
    
    @Autowired
    private IRepositoryUsuario iRepositoryUsuario;
    
    public Result GetAll() {
        Result result = new Result();
        
        try {
            
            List<Usuario> usuarios = iRepositoryUsuario.findAll();
            
            if (!usuarios.isEmpty()) {
                result.object = usuarios;
                result.correct = true;
            }
            
        } catch (Exception ex) {
            result.correct = false;
            result.errorMessage = ex.getLocalizedMessage();
            result.ex = ex;
        }
        return result;
    }
    
    public Result Add(Usuario usuario) {
        
        Result result = new Result();
        
        try {
            
            Usuario savedUser = iRepositoryUsuario.save(usuario);
            
            result.object = savedUser;
            result.correct = true;
            
        } catch (Exception ex) {
            result.correct = false;
            result.errorMessage = ex.getLocalizedMessage();
            result.ex = ex;
        }
        
        return result;
    }
    
    public Result Delete(int IdUsuario) {
        Result result = new Result();
        
        try {
            
            Optional<Usuario> usuario = iRepositoryUsuario.findById(IdUsuario);
            
            if (usuario.isPresent()) {
                
                iRepositoryUsuario.deleteById(IdUsuario);
                result.correct = true;
                
            }
            
        } catch (Exception ex) {
            result.correct = false;
            result.errorMessage = ex.getLocalizedMessage();
            result.ex = ex;
        }
        
        return result;
    }
}
