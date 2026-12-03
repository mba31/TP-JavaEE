package Ex.security;

import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import Ex.domain.UtilisateurRepository;
import Ex.modele.Role;
import Ex.modele.Utilisateur;

// Crée un compte par rôle au démarrage de l'application, s'il n'existe pas déjà
@Component
public class InitialisationComptes implements CommandLineRunner {

    private final UtilisateurRepository ur;
    private final PasswordEncoder encoder;

    public InitialisationComptes(UtilisateurRepository ur, PasswordEncoder encoder) {
        this.ur = ur;
        this.encoder = encoder;
    }

    @Override
    public void run(String... args) {
        creerSiAbsent("admin",        "admin123", Role.ADMIN);
        creerSiAbsent("gestionnaire", "gest123",  Role.GESTIONNAIRE);
        creerSiAbsent("enseignant",   "ens123",   Role.ENSEIGNANT);
        creerSiAbsent("etudiant",     "etu123",   Role.ETUDIANT);
    }

    private void creerSiAbsent(String login, String motDePasseEnClair, Role role) {
        if (!ur.existsById(login)) {
            ur.save(new Utilisateur(login, encoder.encode(motDePasseEnClair), role));
            System.out.println("Compte créé : " + login + " (" + role + ")");
        }
    }
}