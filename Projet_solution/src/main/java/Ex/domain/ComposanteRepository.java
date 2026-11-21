package Ex.domain;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import Ex.modele.Batiment;
import Ex.modele.Composante;
import Ex.modele.Salle;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ComposanteRepository extends JpaRepository<Composante, String> {
	@Query("SELECT COUNT(s) FROM Composante c join c.batiments b "
			+ "join b.salles s where c.acronyme = :acronyme")
	Long compterSalles(@Param("acronyme") String acronyme);
	//exemple: composanteRepository.compterSalles("FDS"); pour récupérer les salles de la FDS 
	
	@Query("select coalesce(sum(s.capacite), 0) from Composante c "
			+ "join c.batiments b join b.salles s where c.acronyme = :acronyme")
	Long calculerCapacite(@Param("acronyme") String acronyme);
	//combien de places assises sont disponible dans les bâtiments exploités par une 
	//composante, par exemple la fds
	
	@Query("select s.typeS, count(s) from Composante c join c.batiments b "
			+ "join b.salles s where c.acronyme = :acronyme "
			+ "group by s.typeS")
	List<Object[]> compterSallesParType(@Param("acronyme") String acronyme);
	//pour compter les salles par leur type. sortie de la frome: td : 5, amphi; 2 ...
	
	@Query("select s from Composante c join c.batiments b "
			+ "join b.salles s where c.acronyme = :acronyme and s.accessibilite = 'oui' ")
	List<Salle> listerSallesPMR(@Param("acronyme") String acronyme);
	//pour lister les salles accessible aux PMR
	
	@Query("select distinct s from Composante c join c.batiments b "
			+ "join b.salles s where c.acronyme = :acronyme")
	List<Salle> listerSalles(@Param("acronyme") String acronyme);
	//pout lister toute les salles d'une composante
	
	@Query("select distinct b from Composante c join c.batiments b "
			+ "where c.acronyme = :acronyme")
	List<Batiment> listerBatiments(@Param("acronyme") String acronyme); 
	//pour lister les bâtiments exploités par une composante

}
