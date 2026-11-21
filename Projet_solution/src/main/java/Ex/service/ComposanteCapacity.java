package Ex.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import Ex.domain.ComposanteRepository;
import Ex.modele.Batiment;
import Ex.modele.Salle; 

@Service
public class ComposanteCapacity implements IComposanteCapacity{
	@Autowired
	private ComposanteRepository composanteRepository;

	@Override
	public Long compterSalles(String acronyme) {
		return composanteRepository.compterSalles(acronyme); 
	}

	@Override
	public Long calculerCapacite(String acronyme) { 
		return composanteRepository.calculerCapacite(acronyme);
	}
	
	@Override
	public List<Object[]> compterSallesParType(String acronyme) {
	    return composanteRepository.compterSallesParType(acronyme);
	}

	@Override
	public List<Salle> listerSallesPMR(String acronyme) {
		return composanteRepository.listerSallesPMR(acronyme);
	}

	@Override
	public List<Salle> listerSalles(String acronyme) {
		return composanteRepository.listerSalles(acronyme); 
	}

	@Override
	public List<Batiment> listerBatiments(String acronyme) {
		return composanteRepository.listerBatiments(acronyme); 
	}
}

