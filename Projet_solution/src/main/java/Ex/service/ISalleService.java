package Ex.service;

import java.util.List;
import java.util.Optional;

import Ex.modele.Salle;

public interface ISalleService {

    // READ
    List<Salle> findAll();

    Optional<Salle> salleParId(String numSalle);

    // CREATE
    void createSalle(Salle salle);

    // UPDATE
    void updateSalle(String numSalle, int capacite,
                     String typeS, String accessibilite,
                     String etage, String codeB);

    // DELETE
    void deleteSalle(String numSalle);
}