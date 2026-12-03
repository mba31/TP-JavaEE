package Ex.domain;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import Ex.modele.Utilisateur;

// exported = false : NE PAS publier ce repository dans l'API Spring Data REST
// (sinon /utilisateurs exposerait les comptes et les hash des mots de passe)
@RepositoryRestResource(exported = false)
public interface UtilisateurRepository extends JpaRepository<Utilisateur, String> {
}