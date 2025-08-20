package com.example.gestion.controller;

import com.example.gestion.model.AuthRequest;
import com.example.gestion.model.Utilisateur;
import com.example.gestion.service.JwtService;
import com.example.gestion.service.UtilisateurService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.security.authentication.*;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import com.example.gestion.dto.UtilisateurDTO;
import com.example.gestion.model.AuthRequest;
import com.example.gestion.model.Utilisateur;
import com.example.gestion.service.JwtService;
import com.example.gestion.service.UtilisateurService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.security.authentication.*;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.logout.SecurityContextLogoutHandler;

import java.util.HashMap;
import java.util.List;
import java.util.Map;


import java.util.HashMap;
import java.util.List;
import java.util.Map;


@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = {"http://localhost:8100", "http://192.168.8.106:8100"}, allowCredentials = "true")

public class AuthController {

    @Autowired
    private UtilisateurService utilisateurService;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtService jwtService;

    // ✅ Inscription avec DTO + vérif mot de passe + notRobot
    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody UtilisateurDTO dto) {
        try {
            System.out.println("📥 Reçu DTO : " + dto);

            // 🔐 Vérification des mots de passe
            if (!dto.getPassword().equals(dto.getConfirmPassword())) {
                System.out.println("❌ Les mots de passe ne correspondent pas.");
                return ResponseEntity.badRequest().body("Les mots de passe ne correspondent pas.");
            }

            // 🔐 Vérification "Je ne suis pas un robot"
            System.out.println("✅ isNotRobot reçu : " + dto.isNotRobot());
            if (!dto.isNotRobot()) {
                System.out.println("❌ Utilisateur n’a pas confirmé qu’il n’est pas un robot.");
                return ResponseEntity.badRequest().body("Vous devez confirmer que vous n'êtes pas un robotttttttttt.");
            }

            // 🔁 Mapping DTO vers Utilisateur
            Utilisateur utilisateur = new Utilisateur();
            utilisateur.setNom(dto.getNom());
            utilisateur.setPrenom(dto.getPrenom());
            utilisateur.setEmail(dto.getEmail());
            utilisateur.setPassword(dto.getPassword());
            utilisateur.setPays(dto.getPays());
            utilisateur.setNumero(dto.getNumero());
            utilisateur.setDateNaissance(dto.getDateNaissance());
            utilisateur.setRole(dto.getRole());
            utilisateur.setNotRobot(dto.isNotRobot());

            System.out.println("✅ Utilisateur construit : " + utilisateur);

            // 💾 Enregistrement
            String msg = utilisateurService.register(utilisateur);
            System.out.println("✅ Utilisateur enregistré avec succès : " + utilisateur.getEmail());

            return ResponseEntity.ok(msg);

        } catch (Exception e) {
            System.out.println("❌ Exception lors de l'enregistrement : " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Erreur lors de l'enregistrement : " + e.getMessage());
        }
    }
    @PostMapping("/logout")
    public ResponseEntity<?> logout(HttpServletRequest request, HttpServletResponse response) {
        // Si tu stockes des tokens : ajouter à une blacklist
        // Sinon, côté frontend tu supprimes le token du stockage

        return ResponseEntity.ok("Déconnexion réussie");}
    // Connexion
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AuthRequest request) {
        try {
            // Authentification
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
            );

            // Génération du token
            String token = jwtService.generateToken(request.getEmail());

            // Récupération de l'utilisateur complet
            Utilisateur user = utilisateurService.findByEmail(request.getEmail());

            // Préparation de la réponse JSON avec token et rôle
            Map<String, Object> response = new HashMap<>();
            response.put("token", token);
            response.put("role", user.getRole());  // Assure-toi que Utilisateur a getRole()

            return ResponseEntity.ok(response);

        } catch (BadCredentialsException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Identifiants incorrects");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Erreur d’authentification");
        }
    }

    // Récupérer tous les utilisateurs
    @GetMapping("/users")
    public ResponseEntity<?> getAllUsers() {
        try {
            List<Utilisateur> users = utilisateurService.getAllUsers();
            return ResponseEntity.ok(users);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Erreur lors de la récupération des utilisateurs");
        }
    }
}
