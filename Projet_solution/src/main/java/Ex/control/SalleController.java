package Ex.control;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import Ex.modele.Salle;
import Ex.modele.TypeSalle;
import Ex.service.ISalleService;
import Ex.service.IBatimentService;
import jakarta.validation.Valid;
import org.springframework.validation.BindingResult;

@Controller
@RequestMapping("/salles")
public class SalleController {

    private final ISalleService ss;
    private final IBatimentService bs;

    public SalleController(ISalleService ss, IBatimentService bs) {
        this.ss = ss;
        this.bs = bs;
    }

    // READ : liste des salles
    @GetMapping
    public String listeSalles(Model model) {
        model.addAttribute("salles", ss.findAll());
        return "salles";
    }

    // CREATE : formulaire
    @GetMapping("/new")
    public String showCreateForm(Model model) {

        Salle salle = new Salle();
        salle.setBatiment(new Ex.modele.Batiment());

        model.addAttribute("salle", salle);
        remplirListes(model);

        return "newSalle";
    }

    // CREATE : enregistrement
    @PostMapping("/create")
    public String createSalle(
            @Valid @ModelAttribute("salle") Salle salle,
            BindingResult result,
            Model model) {

        // Règle métier : le numéro de salle ne doit pas déjà exister
        if (!result.hasFieldErrors("numSalle")
                && ss.salleParId(salle.getNumSalle()).isPresent()) {
            result.rejectValue("numSalle", "doublon", "Cette salle existe déjà.");
        }

        // Un bâtiment doit être choisi
        verifierBatiment(salle, result);

        // Erreurs : on réaffiche le formulaire avec les messages
        if (result.hasErrors()) {
            remplirListes(model);
            return "newSalle";
        }

        ss.createSalle(salle);
        return "redirect:/salles";
    }

    // UPDATE : formulaire
    @GetMapping("/edit/{numSalle}")
    public String showEditForm(
            @PathVariable("numSalle") String numSalle,
            Model model) {

        Salle salle = ss.salleParId(numSalle)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Salle introuvable."
                ));

        model.addAttribute("salle", salle);
        remplirListes(model);

        return "editSalle";
    }

    // UPDATE : enregistrement
    @PostMapping("/update/{numSalle}")
    public String updateSalle(
            @PathVariable("numSalle") String numSalle,
            @Valid @ModelAttribute("salle") Salle salle,
            BindingResult result,
            Model model) {

        // Un bâtiment doit être choisi
        verifierBatiment(salle, result);

        // Erreurs : on réaffiche le formulaire avec les messages
        if (result.hasErrors()) {
            remplirListes(model);
            return "editSalle";
        }

        ss.updateSalle(
                numSalle, salle.getCapacite(), salle.getTypeS().name(),
                salle.getAccessibilite(), salle.getEtage(),
                salle.getBatiment().getCodeB()
        );

        return "redirect:/salles";
    }

    // DELETE
    @PostMapping("/delete/{numSalle}")
    public String deleteSalle(
            @PathVariable("numSalle") String numSalle) {

        ss.deleteSalle(numSalle);
        return "redirect:/salles";
    }

    // Listes nécessaires aux formulaires (bâtiments et types de salle)
    private void remplirListes(Model model) {
        model.addAttribute("batiments", bs.findAll());
        model.addAttribute("types", TypeSalle.values());
    }

    // Vérifie qu'un bâtiment existant a été sélectionné
    private void verifierBatiment(Salle salle, BindingResult result) {
        if (salle.getBatiment() == null
                || salle.getBatiment().getCodeB() == null
                || salle.getBatiment().getCodeB().isBlank()) {
            result.rejectValue("batiment.codeB", "obligatoire", "Veuillez sélectionner un bâtiment.");
        } else if (bs.batimentParCodeB(salle.getBatiment().getCodeB()).isEmpty()) {
            result.rejectValue("batiment.codeB", "introuvable", "Ce bâtiment n'existe pas.");
        }
    }
}