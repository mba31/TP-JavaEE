package Ex.service;

import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import Ex.domain.BatimentRepository;
import Ex.domain.SalleRepository;
import Ex.modele.Batiment;
import Ex.modele.Salle;
import Ex.modele.TypeSalle;

@Service
public class SalleService implements ISalleService {

	private final SalleRepository sr;
	private final BatimentRepository br;
	
	public SalleService(SalleRepository sr, BatimentRepository br) {
		this.sr = sr;
		this.br = br;
	}
	
	@Override
	public List<Salle> findAll() {
		return sr.findAll();
	}

	@Override
	public Optional<Salle> salleParId(String numSalle) {
		return sr.findById(numSalle);
	}

	//CREATE
	@Override
	@Transactional
	public void createSalle(Salle salle) {
		if (sr.existsById(salle.getNumSalle())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "La salle existe déjà."
            );
        }

        if (salle.getBatiment() == null ||
                salle.getBatiment().getCodeB() == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Veuillez sélectionner un bâtiment."
            );
        }

        Batiment batiment = br.findById(salle.getBatiment().getCodeB())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Bâtiment introuvable."
                ));

        salle.setBatiment(batiment);

        sr.save(salle);

	}

	//UPDATE
	@Override
	@Transactional
	public void updateSalle(String numSalle, int capacite, String typeS, String accessibilite, String etage,
			String codeB) {
		Salle salle = sr.findById(numSalle)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "La salle '" + numSalle + "' n'existe pas."
                ));

        Batiment batiment = br.findById(codeB)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Le bâtiment '" + codeB + "' n'existe pas."
                ));

        salle.setCapacite(capacite);
        salle.setTypeS(TypeSalle.valueOf(typeS));
        salle.setAccessibilite(accessibilite);
        salle.setEtage(etage);
        salle.setBatiment(batiment);

        sr.save(salle);

	}

	//DELETE
	@Override
	@Transactional
	public void deleteSalle(String numSalle) {
		Salle salle = sr.findById(numSalle)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "La salle '" + numSalle + "' n'existe pas."
                ));

        sr.delete(salle);

	}

}
