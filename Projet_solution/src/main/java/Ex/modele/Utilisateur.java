package Ex.modele;

import jakarta.persistence.*;

@Entity 
@Table(name = "utilisateur")
public class Utilisateur {
    @Id
    private String login;

    @Column(name="mot_de_passe", nullable = false)
    private String motDePasse;  // hash BCrypt, jamais le mot de passe en clair

    @Enumerated (EnumType.STRING)
    @Column(nullable = false)
    private Role role;

    public Utilisateur() {}

    public Utilisateur(String login, String motDePasse, Role role) {
        this.login = login;
        this.motDePasse = motDePasse;
        this.role = role;
    }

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

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    @Override
    public String toString() {
        // volontairement sans le mot de passe, pour qu'il n'apparaisse jamais dans les logs
        return "Utilisateur [login=" + login + ", role=" + role + "]";
    }
    
}
