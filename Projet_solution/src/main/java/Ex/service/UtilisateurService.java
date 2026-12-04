package Ex.service;

import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import Ex.domain.UtilisateurRepository;
import Ex.modele.Role;
import Ex.modele.Utilisateur;

@Service
public class UtilisateurService implements IUtilisateurService {

    private final UtilisateurRepository ur;
    private final PasswordEncoder encoder;

    public UtilisateurService(UtilisateurRepository ur, PasswordEncoder encoder) {
        this.ur = ur;
        this.encoder = encoder;
    }

    @Override
    public List<Utilisateur> findAll() {
        return ur.findAll(Sort.by("login"));     // triés par login
    }

    @Override
    public boolean existe(String login) {
        return ur.existsById(login);
    }

    // CREATE
    @Override
    @Transactional
    public void creer(String login, String motDePasseEnClair, Role role) {

        if (ur.existsById(login)) {
            throw new IllegalStateException("Le compte '" + login + "' existe déjà.");
        }

        // On ne stocke JAMAIS le mot de passe en clair : seulement son hash BCrypt
        ur.save(new Utilisateur(login, encoder.encode(motDePasseEnClair), role));
    }

    // UPDATE : changement de rôle
    @Override
    @Transactional
    public void changerRole(String login, Role nouveauRole, String loginConnecte) {

        Utilisateur utilisateur = trouver(login);

        if (login.equals(loginConnecte)) {
            throw new IllegalStateException("Vous ne pouvez pas modifier votre propre rôle.");
        }

        if (utilisateur.getRole() == Role.ADMIN && nouveauRole != Role.ADMIN
                && ur.countByRole(Role.ADMIN) <= 1) {
            throw new IllegalStateException("Impossible : c'est le dernier administrateur.");
        }

        utilisateur.setRole(nouveauRole);
        // pas besoin de save() : l'entité est « managée » dans la transaction,
        // Hibernate enregistre automatiquement la modification à la fin de la méthode
    }

    // DELETE
    @Override
    @Transactional
    public void supprimer(String login, String loginConnecte) {

        Utilisateur utilisateur = trouver(login);

        if (login.equals(loginConnecte)) {
            throw new IllegalStateException("Vous ne pouvez pas supprimer votre propre compte.");
        }

        if (utilisateur.getRole() == Role.ADMIN && ur.countByRole(Role.ADMIN) <= 1) {
            throw new IllegalStateException("Impossible : c'est le dernier administrateur.");
        }

        ur.delete(utilisateur);
    }

    // Méthode utilitaire : retrouve un compte ou lève une erreur
    private Utilisateur trouver(String login) {
        return ur.findById(login)
                .orElseThrow(() -> new IllegalStateException("Le compte '" + login + "' n'existe pas."));
    }
}