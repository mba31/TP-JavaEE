package Ex.service;

import java.util.List;
import java.util.Optional;

import Ex.modele.Batiment;
import Ex.modele.Campus;


public interface IBatimentService {

	List<Batiment> batimentsParCampus(Campus campus) ;
	
	List<Batiment> findAll();
	
	Optional<Batiment> batimentParCodeB(String id);
	
	int capaciteTotale(String codeB);
	
	void createBatiemnt(Batiment batiment);
	
	void updateBatiment(String codeB, int anneeC, String nomCampus);
	
	void deleteBatiment(String codeB);
	
	void associerComposante(String codeB, String acronyme);

	void dissocierComposante(String codeB, String acronyme);
}