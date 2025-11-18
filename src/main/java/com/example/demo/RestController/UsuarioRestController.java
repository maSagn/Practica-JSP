
package com.example.demo.RestController;

import com.example.demo.JPA.Result;
import com.example.demo.JPA.Usuario;
import com.example.demo.Service.ServiceUsuario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("usuarioapijpa")
public class UsuarioRestController {
    
    @Autowired
    private ServiceUsuario serviceUsuario;
    
    @GetMapping
    public ResponseEntity GetAll() {
        Result result = serviceUsuario.GetAll();
        return ResponseEntity.ok(result);
    }
    
    @PostMapping
    public ResponseEntity Add(@RequestBody Usuario usuario) {
        Result result = serviceUsuario.Add(usuario);
        return ResponseEntity.ok(result);
    }
    
    @DeleteMapping("/{IdUsuario}")
    public ResponseEntity Delete(@PathVariable int IdUsuario) {
        Result result = serviceUsuario.Delete(IdUsuario);
        return ResponseEntity.ok(result);
    }
    
}
