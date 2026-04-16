package com.example.gameapi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@SpringBootApplication
@RestController
@RequestMapping("/api")
public class GameApiApplication {

    // Almacenamiento temporal de usuarios
    private final Map<String, User> users = new HashMap<>();

    public static void main(String[] args) {
        SpringApplication.run(GameApiApplication.class, args);
        System.out.println("✅ API corriendo en: http://localhost:8080/api/games");
    }

    // ==================== ENDPOINTS DE JUEGOS ====================

    @GetMapping("/games")
    public List<Game> getGames() {
        return Arrays.asList(
                new Game(1, "Zenless Zone Zero", "", "🚗 ZENLESS ZONE ZERO: Nuevo parche 1.1", "01YuCEPTK8c"),
                new Game(2, "Dragon Ball Legends", "", "🔥 NUEVO EVENTO: Torneo de Artes Marciales!", "vKOoeId5r90"),
                new Game(3, "Dokkan Battle", "", "🎉 NUEVA CELEBRACIÓN: 5to Aniversario!", "0lS14vFi0JI")
        );
    }

    // ==================== ENDPOINTS DE AUTENTICACIÓN ====================

    @PostMapping("/register")
    public Map<String, String> register(@RequestBody User user) {
        Map<String, String> response = new HashMap<>();

        // Validar campos
        if (user.getUsername() == null || user.getUsername().isEmpty()) {
            response.put("success", "false");
            response.put("error", "El usuario es obligatorio");
            return response;
        }

        if (user.getEmail() == null || user.getEmail().isEmpty()) {
            response.put("success", "false");
            response.put("error", "El email es obligatorio");
            return response;
        }

        if (user.getPassword() == null || user.getPassword().isEmpty()) {
            response.put("success", "false");
            response.put("error", "La contraseña es obligatoria");
            return response;
        }

        // Verificar si usuario ya existe
        if (users.containsKey(user.getUsername())) {
            response.put("success", "false");
            response.put("error", "El usuario ya existe");
            return response;
        }

        // Guardar usuario
        users.put(user.getUsername(), user);
        response.put("success", "true");
        response.put("message", "Usuario registrado exitosamente");
        return response;
    }

    @PostMapping("/login")
    public Map<String, String> login(@RequestBody LoginRequest request) {
        Map<String, String> response = new HashMap<>();

        // Validar campos
        if (request.getUsername() == null || request.getUsername().isEmpty()) {
            response.put("success", "false");
            response.put("error", "El usuario es obligatorio");
            return response;
        }

        if (request.getPassword() == null || request.getPassword().isEmpty()) {
            response.put("success", "false");
            response.put("error", "La contraseña es obligatoria");
            return response;
        }

        // Buscar usuario
        User user = users.get(request.getUsername());

        if (user != null && user.getPassword().equals(request.getPassword())) {
            response.put("success", "true");
            response.put("message", "Login exitoso");
            response.put("username", user.getUsername());
            response.put("fullName", user.getFullName());
            response.put("email", user.getEmail());
        } else {
            response.put("success", "false");
            response.put("error", "Usuario o contraseña incorrectos");
        }

        return response;
    }
}

// ==================== CLASES MODELO ====================

// Clase Game (juegos)
class Game {
    private int id;
    private String name;
    private String imageUrl;
    private String description;
    private String videoId;

    public Game(int id, String name, String imageUrl, String description, String videoId) {
        this.id = id;
        this.name = name;
        this.imageUrl = imageUrl;
        this.description = description;
        this.videoId = videoId;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getImageUrl() { return imageUrl; }
    public String getDescription() { return description; }
    public String getVideoId() { return videoId; }
}

// Clase User (usuario)
class User {
    private String username;
    private String email;
    private String password;
    private String fullName;

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
}

// Clase LoginRequest (solicitud de login)
class LoginRequest {
    private String username;
    private String password;

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}