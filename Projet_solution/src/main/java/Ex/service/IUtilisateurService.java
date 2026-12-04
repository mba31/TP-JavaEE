package Ex.service;

import java.util.List;

import Ex.modele.Role;
import Ex.modele.Utilisateur;

public interface IUtilisateurService {

    List<Utilisateur> findAll();

    boolean existe(String login);

    // Crée un compte ; le mot de passe est chiffré avant d'être enregistré
    void creer(String login, String motDePasseEnClair, Role role);

    // loginConnecte : l'admin qui fait l'action (pour l'empêcher de modifier son propre compte)
    void changerRole(String login, Role nouveauRole, String loginConnecte);

    void supprimer(String login, String loginConnecte);
}