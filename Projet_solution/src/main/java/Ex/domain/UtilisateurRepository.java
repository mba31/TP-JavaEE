package Ex.domain;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import Ex.modele.Utilisateur;
import Ex.modele.Role;

// exported = false : NE PAS publier ce repository dans l'API Spring Data REST
// (sinon /utilisateurs exposerait les comptes et les hash des mots de passe)
@RepositoryRestResource(exported = false)
public interface UtilisateurRepository extends JpaRepository<Utilisateur, String> {

    // Nombre de comptes ayant un rôle donné (ex : combien d'ADMIN ?)
    long countByRole(Role role);
}