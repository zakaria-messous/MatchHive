package com.matchhive.user.service;

import com.matchhive.user.model.User;
import com.matchhive.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder; // Assure-toi d’avoir un bean BCrypt

    public User create(User input) {
        if (input.getEmail() == null || input.getEmail().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Email requis");
        }
        if (userRepository.existsByEmail(input.getEmail())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email déjà utilisé");
        }

        // Hash du mot de passe si fourni
        if (input.getPassword() != null && !input.getPassword().isBlank()) {
            input.setPassword(passwordEncoder.encode(input.getPassword()));
        } else {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Mot de passe requis");
        }

        // Rôle par défaut si manquant (ex: USER)
        if (input.getRole() == null || input.getRole().isBlank()) {
            input.setRole("USER");
        }

        return userRepository.save(input);
    }

    public User getById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Utilisateur introuvable"));
    }

    public List<User> getAll() {
        return userRepository.findAll();
    }

    public User update(Long id, User patch) {
        User u = userRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Utilisateur introuvable"));

        if (patch.getFirstName() != null) u.setFirstName(patch.getFirstName());
        if (patch.getLastName() != null) u.setLastName(patch.getLastName());

        if (patch.getEmail() != null) {
            // vérifier unicité si email change
            if (!patch.getEmail().equals(u.getEmail()) && userRepository.existsByEmail(patch.getEmail())) {
                throw new ResponseStatusException(HttpStatus.CONFLICT, "Email déjà utilisé");
            }
            u.setEmail(patch.getEmail());
        }

        if (patch.getPassword() != null && !patch.getPassword().isBlank()) {
            u.setPassword(passwordEncoder.encode(patch.getPassword()));
        }

        if (patch.getPhoneNumber() != null) u.setPhoneNumber(patch.getPhoneNumber());
        if (patch.getRole() != null) u.setRole(patch.getRole());

        return userRepository.save(u);
    }

    public void delete(Long id) {
        if (!userRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Utilisateur introuvable");
        }
        userRepository.deleteById(id);
    }
}
