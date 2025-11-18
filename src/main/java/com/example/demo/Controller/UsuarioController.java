
package com.example.demo.Controller;

import com.example.demo.ML.Result;
import com.example.demo.ML.Usuario;
import java.util.List;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.client.RestTemplate;

@Controller
@RequestMapping("usuario")
public class UsuarioController {
    
    @GetMapping
    public String Index(Model model) {
        
        RestTemplate restTemplate = new RestTemplate();
        
        String url = "http://localhost:8080/usuarioapijpa";
        
        ResponseEntity<Result<List<Usuario>>> responseEntity = restTemplate.exchange(url, 
                HttpMethod.GET, HttpEntity.EMPTY,
                new ParameterizedTypeReference<Result<List<Usuario>>>() {
                    
                });
        
        if (responseEntity.getStatusCode() == HttpStatusCode.valueOf(200)) {
            model.addAttribute("usuario", new Usuario());
            
            Result result = responseEntity.getBody();
            
            if (result.correct) {
                model.addAttribute("usuarios", result.object);
            } else {
                model.addAttribute("usuarios", null);
            }
        }
        return "UsuarioIndex";
    }
    
    @GetMapping("add")
    public String Add(Model model) {
        return "UsuarioForm";
    }
    
    @PostMapping("add")
    public String Add(@ModelAttribute("Usuario") Usuario usuario, Model model) {
        
        RestTemplate restTemplate = new RestTemplate();
        
        String url = "http://localhost:8080/usuarioapijpa";
        
        ResponseEntity<Result> responseEntity = restTemplate.exchange(url,
                HttpMethod.POST, new HttpEntity<>(usuario), 
                new ParameterizedTypeReference<Result>() {
                    
                });
        
        if (responseEntity.getStatusCode() == HttpStatusCode.valueOf(200)) {
            model.addAttribute("usuario", new Usuario());
            
            Result result = responseEntity.getBody();
        }
        
        return "redirect:/usuario";
    }
    
    @GetMapping("/{IdUsuario}")
    public String Delete(@PathVariable int IdUsuario, Model model) {
        
        RestTemplate restTemplate = new RestTemplate();
        
        String url = "http://localhost:8080/usuarioapijpa/";
        
        ResponseEntity<Result> responseEntity = restTemplate.exchange(url + IdUsuario, 
                HttpMethod.DELETE, HttpEntity.EMPTY, 
                new ParameterizedTypeReference<Result>() {
                    
                });
        
        if (responseEntity.getStatusCode() == HttpStatusCode.valueOf(200)) {
            model.addAttribute("usuario", new Usuario());
            
            Result result = responseEntity.getBody();
            
        }
        
        return "redirect:/usuario";
    }
    
}
