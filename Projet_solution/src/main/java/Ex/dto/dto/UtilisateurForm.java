package Ex.dto.dto;

import jakarta.validation.constraints.*;

import Ex.modele.Role;

// Données saisies dans le formulaire « Créer un compte ».
// Ce n'est PAS une entité : rien n'est enregistré tel quel en base.
public class UtilisateurForm {

    @NotBlank(message = "Le login est obligatoire.")
    @Size(max = 30, message = "Le login doit faire au plus 30 caractères.")
    @Pattern(regexp = "[a-zA-Z0-9._-]*",
             message = "Le login ne peut contenir que des lettres, chiffres, points, tirets et _.")
    private String login;

    @NotBlank(message = "Le mot de passe est obligatoire.")
    @Size(min = 6, max = 72, message = "Le mot de passe doit faire entre 6 et 72 caractères.")
    private String motDePasse;          // EN CLAIR : sera chiffré par le service

    @NotBlank(message = "Veuillez confirmer le mot de passe.")
    private String confirmation;        // doit être identique à motDePasse (vérifié dans le contrôleur)

    @NotNull(message = "Le rôle est obligatoire.")
    private Role role;

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getMotDePasse() {
        return motDePasse;
    }

    public void setMotDePasse(String motDePasse) {
        this.motDePasse = motDePasse;
    }

    public String getConfirmation() {
        return confirmation;
    }

    public void setConfirmation(String confirmation) {
        this.confirmation = confirmation;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }
}