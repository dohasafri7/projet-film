package ma.emsi.film.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
public class HomeController {
    
    @GetMapping("/")
    public Map<String, Object> home() {
        Map<String, Object> response = new HashMap<>();
        response.put("message", "Bienvenue dans RecomApp - Application de Recommandations");
        response.put("version", "1.0.0");
        response.put("status", "running");
        
        Map<String, String> endpoints = new HashMap<>();
        endpoints.put("users", "/users");
        endpoints.put("media", "/media");
        endpoints.put("reviews", "/reviews");
        endpoints.put("recommendations", "/recommendations/{userId}");
        endpoints.put("h2-console", "/h2-console");
        
        response.put("available_endpoints", endpoints);
        
        return response;
    }
}
