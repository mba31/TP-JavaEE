package Ex.service;

import java.util.List;

import Ex.modele.Batiment;
import Ex.modele.Salle;

public interface IComposanteCapacity {
	Long compterSalles(String acronyme);
	Long calculerCapacite(String acronyme);
	List<Object[]> compterSallesParType(String acronyme);
	List<Salle> listerSallesPMR(String acronyme);
	List<Salle> listerSalles(String acronyme);
	List<Batiment> listerBatiments(String acronyme);
	
}
