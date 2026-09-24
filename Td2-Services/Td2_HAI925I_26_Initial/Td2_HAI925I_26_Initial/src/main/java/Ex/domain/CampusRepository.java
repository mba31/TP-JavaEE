package Ex.domain;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import Ex.modele.Campus;


@Repository
public interface CampusRepository extends JpaRepository<Campus, String> {
	
	List<Campus> findByVille(String ville);
	
	@Query("SELECT c.nomC, bts.codeB FROM Campus c "
			+ "JOIN c.batiments bts ")	
	List<String[]> campusEtCodeB();
	
}
