package Ex.service;

import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import Ex.domain.ComposanteRepository;
import Ex.modele.Composante;
import Ex.modele.Batiment;

@Service 
public class ComposanteService implements IComposanteService {
	private final ComposanteRepository cr;
	
	public ComposanteService(ComposanteRepository cr) {
		this.cr = cr;
	}

	//READ: toutes les composantes
	@Override
	public List<Composante> findAll() {
		return cr.findAll();
	}

	//READ: une composante
	@Override
	public Optional<Composante> composanteParId(String acronyme) {
		return cr.findById(acronyme); 
	}

	//CREATE
	@Override
	@Transactional
	public void createComposante(Composante composante) {

	    if (cr.existsById(composante.getAcronyme())) {
	        throw new ResponseStatusException(
	                HttpStatus.CONFLICT,
	                "Cette composante existe déjà."
	        );
	    }

	    cr.save(composante);
	}

	//UPDATE
	@Override
	@Transactional
	public void updateComposante(String acronyme, String nom, String responsable) {
		Composante composante = cr.findById(acronyme).orElseThrow(() -> new ResponseStatusException(
				HttpStatus.NOT_FOUND, "la composante '"+acronyme+"' n'existe pas."));

		composante.setNom(nom);
		composante.setResponsable(responsable);
		
		cr.save(composante);
	}
	
	//DELETE
	@Override
	@Transactional
	public void deleteComposante(String acronyme) {
		Composante composante = cr.findById(acronyme).orElseThrow(() -> new ResponseStatusException(
				HttpStatus.NOT_FOUND, "La composante '"+acronyme+"' n'existe pas."));
		//on ne supprime pas un acronyme encore associé à des batiments
		if(!cr.listerBatiments(acronyme).isEmpty()) {
			throw new ResponseStatusException(
					HttpStatus.CONFLICT, "Cette composante exploite encore des bâtiments.");
		}
		cr.delete(composante); 

	}

	//Batiments exploités par une composante
	@Override
	@Transactional
	public List<Batiment> batimentsParComposante(String acronyme) {
		if(!cr.existsById(acronyme)) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, 
					"Composante introuvable.");
		}
		return cr.listerBatiments(acronyme); 
		
	}

}
