package com.example.gestion.service;

import com.example.gestion.model.Utilisateur;
import com.example.gestion.repository.UtilisateurRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UtilisateurService {
    // Ajoute cette méthode
    public Utilisateur findByEmail(String email) {
        return utilisateurRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé avec email: " + email));
    }
    @Autowired
    private UtilisateurRepository utilisateurRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public String register(Utilisateur utilisateur) {
        if (utilisateur.getEmail() == null || utilisateur.getEmail().isBlank()) {
            throw new IllegalArgumentException("L'adresse email est obligatoire.");
        }
        if (utilisateurRepository.findByEmail(utilisateur.getEmail()).isPresent()) {
            throw new IllegalArgumentException("Email déjà utilisé");
        }

        String email = utilisateur.getEmail().toLowerCase().trim();

        // Regex stricte pour adresse Gmail valide
        String regexGmailStrict = "^[a-zA-Z0-9]+(?:[._%+-][a-zA-Z0-9]+)*@gmail\\.com$";

        if (!email.matches(regexGmailStrict)) {
            throw new IllegalArgumentException("L'adresse email doit être une adresse Gmail valide.");
        }

        if (utilisateur.getPassword() == null || utilisateur.getPassword().isBlank()) {
            throw new IllegalArgumentException("Le mot de passe est obligatoire.");
        }

        utilisateur.setPassword(passwordEncoder.encode(utilisateur.getPassword()));
        utilisateurRepository.save(utilisateur);

        return "Utilisateur enregistré avec succès";
    }

    public List<Utilisateur> getAllUsers() {
        return utilisateurRepository.findAll();
    }

    public Optional<Utilisateur> getUserById(String id) {
        return utilisateurRepository.findById(id);
    }

    public Utilisateur updateUser(String id, Utilisateur updatedUser) {
        return utilisateurRepository.findById(id).map(user -> {
            user.setNom(updatedUser.getNom());
            user.setEmail(updatedUser.getEmail());

            if (updatedUser.getPassword() != null && !updatedUser.getPassword().isEmpty()) {
                user.setPassword(passwordEncoder.encode(updatedUser.getPassword()));
            }
            return utilisateurRepository.save(user);
        }).orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));
    }

    public void deleteUser(String id) {
        utilisateurRepository.deleteById(id);
    }
}
