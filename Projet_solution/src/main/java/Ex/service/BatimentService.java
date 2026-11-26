package Ex.service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import Ex.domain.BatimentRepository;
import Ex.modele.Batiment;
import Ex.modele.Campus;
import Ex.modele.Salle;
import Ex.domain.CampusRepository;

import java.util.List;
import java.util.Optional;

import Ex.modele.Composante;
import Ex.domain.ComposanteRepository;

@Service
public class BatimentService implements IBatimentService {

	private final BatimentRepository br;
	private final CampusRepository cr;
	private final ComposanteRepository compRepository;

    @Autowired
    public BatimentService(BatimentRepository br, CampusRepository cr, ComposanteRepository compRepository) {
        this.br = br;
        this.cr = cr;
        this.compRepository = compRepository;
    }

    public List<Batiment> findAll() {
        return br.findAll();
    }
       
    public List<Batiment> batimentsParCampus(Campus campus) {
        return br.findByCampus(campus);
    }

	public Optional<Batiment> batimentParCodeB(String id) {
		return br.findByCodeB(id);
	}

	@Transactional(readOnly = true)
	@Override
	public int capaciteTotale(String codeB) {
		Batiment batiment = batimentParCodeB(codeB).orElseThrow(() -> 
		new ResponseStatusException(HttpStatus.NOT_FOUND, 
				"Le batiment '"+codeB+"' n'existe pas."));
		int total = 0;
		for (Salle salle: batiment.getSalles()) {
			total += salle.getCapacite();
		}
		return total;
	}

	@Override
	@Transactional
	public void createBatiemnt(Batiment batiment) {
		if(br.existsById(batiment.getCodeB())) {
			throw new ResponseStatusException(HttpStatus.CONFLICT, 
					"Le batiment existe déjà.");
		}
		
		if(batiment.getCampus() == null || batiment.getCampus().getNomC() == null) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST, 
					"Veuillez selectionner un campus.");			
		}
		Campus campus = cr.findById(batiment.getCampus().getNomC())
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, 
						"Campus introuvable."));
		batiment.setCampus(campus);
		br.save(batiment);
		
	}

	@Override
	public void updateBatiment(String codeB, int anneeC, String nomCampus) {
		Batiment batiment = br.findById(codeB)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, 
						"Le batiment '"+codeB+"' n'existe pas."));
		Campus campus = cr.findById(nomCampus)
				.orElseThrow(() -> new ResponseStatusException(
	                    HttpStatus.NOT_FOUND,
	                    "Le campus '" + nomCampus + "' n'existe pas."
	            ));
		batiment.setAnneeC(anneeC);
		batiment.setCampus(campus);

		br.save(batiment);
	}

	@Override
	public void deleteBatiment(String codeB) {
		Batiment batiment = br.findById(codeB)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, 
						"Le batiment '"+codeB+"' n'existe pas."));
		br.delete(batiment);
		
	}

	@Override
	@Transactional
	public void associerComposante(String codeB, String acronyme) {

	    Batiment batiment = br.findById(codeB)
	            .orElseThrow(() -> new ResponseStatusException(
	                    HttpStatus.NOT_FOUND,
	                    "Bâtiment introuvable."
	            ));

	    Composante composante = compRepository.findById(acronyme)
	            .orElseThrow(() -> new ResponseStatusException(
	                    HttpStatus.NOT_FOUND,
	                    "Composante introuvable."
	            ));

	    boolean dejaAssociee = batiment.getComposantes()
	            .stream()
	            .anyMatch(c -> c.getAcronyme().equals(acronyme));

	    if (!dejaAssociee) {
	        batiment.getComposantes().add(composante);
	    }
	}

	@Override
	@Transactional
	public void dissocierComposante(String codeB, String acronyme) {

	    Batiment batiment = br.findById(codeB)
	            .orElseThrow(() -> new ResponseStatusException(
	                    HttpStatus.NOT_FOUND,
	                    "Bâtiment introuvable."
	            ));

	    batiment.getComposantes()
	            .removeIf(c -> c.getAcronyme().equals(acronyme));
	}


}