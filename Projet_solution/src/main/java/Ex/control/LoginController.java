package Ex.control;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class LoginController {

    // Affiche la page de connexion.
    // L'envoi du formulaire (POST /login) n'est PAS traité ici :
    // il est intercepté par Spring Security, qui vérifie l'identifiant et le mot de passe.
    @GetMapping("/login")
    public String login() {
        return "login";
    }
}
