package Ex.domain;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import Ex.modele.Salle;

@Repository 
public interface SalleRepository extends JpaRepository<Salle, String> {
	
	@Query(value = "SELECT * FROM salle ORDER BY batiment",
			nativeQuery = true)
			List<Salle> findAllOrderByBatiment();
	
	@Query(value = "SELECT s FROM Salle s WHERE s.typeS = 'td' AND s.batiment.codeB = 'triolet_b36'")
		List<Salle> sallesTdBatiment36();
}
