package Ex.service;

import java.util.List;
import java.util.Optional;

import Ex.modele.Composante;
import Ex.modele.Batiment;

public interface IComposanteService {

    List<Composante> findAll();

    Optional<Composante> composanteParId(String acronyme);

    void createComposante(Composante composante);

    void updateComposante(String acronyme, String nom,
                         String responsable);

    void deleteComposante(String acronyme);

    List<Batiment> batimentsParComposante(String acronyme);
}