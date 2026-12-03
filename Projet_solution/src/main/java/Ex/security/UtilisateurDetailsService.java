package Ex.security;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import Ex.domain.UtilisateurRepository;
import Ex.modele.Utilisateur;

@Service
public class UtilisateurDetailsService implements UserDetailsService {

    private final UtilisateurRepository ur;

    public UtilisateurDetailsService(UtilisateurRepository ur) {
        this.ur = ur;
    }

    // Appelée automatiquement par Spring Security quand quelqu'un essaie de se connecter
    @Override
    public UserDetails loadUserByUsername(String login) throws UsernameNotFoundException {

        Utilisateur utilisateur = ur.findById(login)
                .orElseThrow(() -> new UsernameNotFoundException(
                        "Utilisateur '" + login + "' introuvable."));

        return User.withUsername(utilisateur.getLogin())
                .password(utilisateur.getMotDePasse())      // le hash BCrypt stocké en base
                .roles(utilisateur.getRole().name())        // ex : "ADMIN" devient le rôle ROLE_ADMIN
                .build();
    }
}