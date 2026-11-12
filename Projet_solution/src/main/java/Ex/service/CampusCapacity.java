package Ex.service;

import java.util.List;
import org.springframework.stereotype.Service;
import Ex.domain.CampusRepository;
import Ex.modele.Salle;
import Ex.modele.TypeSalle;

@Service
public class CampusCapacity implements ICampusCapacity{
	
	private final CampusRepository cr;

    public CampusCapacity(CampusRepository cr) {
        this.cr = cr;
    }

    @Override
    public List<Object[]> nombreBatimentsParCampus() {
        return cr.campusEtComptageBats();
    }

	@Override
	public List<Object[]> nombreSallesParCampus() {
		return cr.campusEtComptageSalles();
	}

	@Override
	public Long compterSallesTDPMR() {
		return cr.compterSallesTDPMR(TypeSalle.td);
	}
	
	@Override
	public List<Salle> amphiTriolet() {
		return cr.amphiTriolet(TypeSalle.amphi);
	}
	
	@Override
	public Long capaciteCampus(String nomC) {
		return cr.capaciteCampus(nomC);
	}
	
	@Override
	public Long capaciteBatiment(String codeB) {
		return cr.capaciteBatiment(codeB);
	}
	
	
	//pour les 2 méthodes suivantes, il faut diviser la capacité de chaque salle par 30
	// et pas la capacité de batiment total 
	//car on veut savoire cahque salle combien de groupe de 30 peut acceuillir
	//sans que les places qui restent soient ajoutées à une autre salle
	@Override
	public int nombreGroupesCampus(String nomC) {
		int total = 0;
		for (Integer capacite : cr.capacitesSallesCampus(nomC)) {
			total += capacite / 30;
		}
		return total;
	}
	
	@Override
	public int nombreGroupesBatiment(String codeB) {
		int total = 0;
		for(Integer capacite : cr.capacitesSallesBatiment(codeB)) {
			total += capacite / 30;
		}
		return total;
	}
	
	@Override
	public int nombreGroupesCoursCampus(String nomC) {
	    int total = 0;
	    List<TypeSalle> types = List.of(TypeSalle.sc, TypeSalle.amphi);
	    for (Integer capacite : cr.capacitesSallesCoursCampus(nomC, types)) {
	        total += capacite / 30;
	    }
	    return total;
	}


	@Override
	public int nombreGroupesCoursBatiment(String codeB) {
	    int total = 0;
	    List<TypeSalle> types = List.of(TypeSalle.sc, TypeSalle.amphi);
	    for (Integer capacite : cr.capacitesSallesCoursBatiment(codeB, types)) {
	        total += capacite / 30;
	    }
	    return total;
	}
	
	@Override 
	public List<Salle> sallesAccessiblesCampus(String nomC) {
		return cr.sallesAccessiblesCampus(nomC); 
	}
	
}
