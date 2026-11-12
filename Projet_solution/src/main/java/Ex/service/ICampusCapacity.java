package Ex.service;

import java.util.List;

import Ex.modele.Salle;

public interface ICampusCapacity {
	List<Object[]> nombreBatimentsParCampus();
	List<Object[]> nombreSallesParCampus();
	Long compterSallesTDPMR();
	List<Salle> amphiTriolet();
	Long capaciteCampus(String nomC);
	Long capaciteBatiment(String codeB);
	int nombreGroupesCampus(String nomC);
	int nombreGroupesBatiment(String codeB);
	int nombreGroupesCoursCampus(String nomC);
	int nombreGroupesCoursBatiment(String codeB);
	List<Salle> sallesAccessiblesCampus(String nomC);
}
