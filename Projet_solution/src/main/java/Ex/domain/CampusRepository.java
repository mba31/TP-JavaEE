package Ex.domain;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import Ex.modele.Campus;
import Ex.modele.Salle;
import Ex.modele.TypeSalle;


@Repository
public interface CampusRepository extends JpaRepository<Campus, String> {
	
	List<Campus> findByVille(String ville);
	

	@Query("SELECT c.nomC, count(bts.codeB) cpt_bat FROM Campus c "
			+ "JOIN c.batiments bts group by c.nomC")	
	List<Object[]> campusEtComptageBats();
	
	@Query("SELECT DISTINCT c FROM Campus c JOIN FETCH c.batiments")
	List<Campus> findAllWithBatiments();

	@Query("SELECT DISTINCT c FROM Campus c JOIN FETCH c.batiments WHERE c = :campus")
	Optional<Campus> findByCampusWithAllBatiments(@Param("campus") Campus campus);
	
	@Query(" SELECT c.nomC, COUNT(s) FROM Campus c LEFT JOIN c.batiments b LEFT JOIN b.salles s GROUP BY c.nomC")
		List<Object[]> campusEtComptageSalles();
		
	@Query("SELECT  COUNT(s) FROM Salle s join s.batiment b join b.campus c where "
			+ "c.ville = 'Montpellier' and s.typeS = :type "
			+ "and s.capacite < 40 and s.accessibilite = 'oui'")
	Long compterSallesTDPMR(@Param("type") TypeSalle type);
	
	@Query("select s from Salle s join s.batiment b join b.campus c "
			+ " where c.nomC = 'Triolet' "
			+ " and s.typeS = :type and s.capacite >= 80")
	List<Salle> amphiTriolet(@Param("type") TypeSalle type);
	
	@Query("select sum(s.capacite) from Salle s join s.batiment b join b.campus c "
			+ "where c.nomC = :nomC")
	Long capaciteCampus(@Param("nomC") String nomC);
	
	@Query("select sum(s.capacite) from Salle s join s.batiment b "
			+ "where b.codeB = :codeB")
	Long capaciteBatiment(@Param("codeB") String codeB);
	
	@Query("select s.capacite from Salle s join s.batiment b join b.campus c"
			+ " where c.nomC = :nomC ")
	List<Integer> capacitesSallesCampus(@Param("nomC") String nomC);
	
	@Query("select s.capacite from Salle s join s.batiment b "
			+ " where b.codeB = :codeB")
	List<Integer> capacitesSallesBatiment(@Param("codeB") String codeB);
	
	@Query(" SELECT s.capacite FROM Salle s JOIN s.batiment b JOIN b.campus c " 
			+ "WHERE c.nomC = :nomC "
			+ "AND s.typeS IN :types")
	List<Integer> capacitesSallesCoursCampus(@Param("nomC") String nomC, @Param("types") List<TypeSalle> types);

	@Query("SELECT s.capacite FROM Salle s JOIN s.batiment b "
				+ "WHERE b.codeB = :codeB AND s.typeS IN :types ")
	List<Integer> capacitesSallesCoursBatiment(@Param("codeB") String codeB, @Param("types") List<TypeSalle> types);
	
	@Query("select s from Salle s join s.batiment b join b.campus c "
			+ "where c.nomC = :nomC and s.accessibilite = 'oui' "
			+ "and s.capacite >= 30")
	List<Salle> sallesAccessiblesCampus(@Param("nomC") String nomC);
	
	
	
}
