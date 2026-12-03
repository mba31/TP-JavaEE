package Ex.control;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import Ex.service.IBatimentService;
import Ex.service.ICampusService;
import Ex.modele.Batiment;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.validation.BindingResult;
import jakarta.validation.Valid;
import Ex.modele.Campus;

import Ex.service.IComposanteService;

@Controller
@RequestMapping("/batiments")
public class BatimentController {

    private final IBatimentService bs;
    private final ICampusService cs;
    private final IComposanteService compS;

    public BatimentController(IBatimentService bs, ICampusService cs, IComposanteService compS) {
        this.bs = bs;
        this.cs = cs;
        this.compS = compS;
    }

    @GetMapping
    public String listeBatiments(Model model) {

        model.addAttribute("batiments", bs.findAll());

        return "batiments";
    }
    
    @GetMapping("/{codeB}")
    public String afficheBatiment(@PathVariable("codeB") String codeB, Model model) {
    	 Batiment batiment = bs.batimentParCodeB(codeB) 
    			 .orElseThrow(() -> new ResponseStatusException(
    					 HttpStatus.NOT_FOUND, 
    					 "Le batiment '" + codeB + "' n'existe pas."));
    	 model.addAttribute("batiment", batiment);
    	 model.addAttribute("capaciteTotale", bs.capaciteTotale(codeB));
    	 model.addAttribute("toutesLesComposantes", compS.findAll());
         return "afficheBatiment";
    }
    
    // CREATE : afficher le formulaire
    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("batiment", new Batiment());
        model.addAttribute("campuses", cs.findAll());
        return "newBatiment";
    }
    
	 // CREATE : enregistrer un bâtiment
    @PostMapping("/create")
    public String createBatiment(
            @Valid @ModelAttribute("batiment") Batiment batiment,
            BindingResult result,
            Model model) {

        // Règle métier : le code ne doit pas déjà exister
        if (!result.hasFieldErrors("codeB")
                && bs.batimentParCodeB(batiment.getCodeB()).isPresent()) {
            result.rejectValue("codeB", "doublon", "Ce bâtiment existe déjà.");
        }

        // Un campus existant doit être choisi
        String nomCampus = batiment.getCampus() != null ? batiment.getCampus().getNomC() : null;
        if (nomCampus == null || nomCampus.isBlank()) {
            result.rejectValue("campus.nomC", "obligatoire", "Veuillez sélectionner un campus.");
        } else if (cs.campusParId(nomCampus).isEmpty()) {
            result.rejectValue("campus.nomC", "introuvable", "Ce campus n'existe pas.");
        }

        // Erreurs : on réaffiche le formulaire avec les messages
        if (result.hasErrors()) {
            model.addAttribute("campuses", cs.findAll());
            return "newBatiment";
        }

        bs.createBatiemnt(batiment);
        return "redirect:/batiments";
    }
    
    // UPDATE : afficher le formulaire
    @GetMapping("/edit/{codeB}")
    public String showEditForm(@PathVariable("codeB") String codeB, Model model) {

        Batiment batiment = bs.batimentParCodeB(codeB)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Bâtiment introuvable."));

        model.addAttribute("batiment", batiment);
        model.addAttribute("campuses", cs.findAll());

        return "editBatiment";
    }

    // UPDATE : enregistrer les modifications
    @PostMapping("/update/{codeB}")
    public String updateBatiment(
            @PathVariable("codeB") String codeB,
            @Valid @ModelAttribute("batiment") Batiment batiment,
            BindingResult result,
            @RequestParam(value = "nomCampus", required = false) String nomCampus,
            Model model) {

        // Un campus existant doit être choisi
        boolean campusInvalide = nomCampus == null || nomCampus.isBlank()
                || cs.campusParId(nomCampus).isEmpty();

        // Erreurs : on réaffiche le formulaire avec les messages
        if (result.hasErrors() || campusInvalide) {
            if (campusInvalide) {
                model.addAttribute("erreurCampus", "Veuillez sélectionner un campus existant.");
            } else {
                // pour garder le campus choisi sélectionné dans la liste
                batiment.setCampus(new Campus(nomCampus, null));
            }
            model.addAttribute("campuses", cs.findAll());
            return "editBatiment";
        }

        bs.updateBatiment(codeB, batiment.getAnneeC(), nomCampus);

        return "redirect:/batiments";
    }

    // DELETE : supprimer un bâtiment
    @PostMapping("/delete/{codeB}")
    public String deleteBatiment(@PathVariable("codeB") String codeB) {
        bs.deleteBatiment(codeB);
        return "redirect:/batiments";
    }

    // Associer une composante à un bâtiment
    @PostMapping("/{codeB}/associer")
    public String associerComposante(@PathVariable("codeB") String codeB, @RequestParam("acronyme") String acronyme) {
        bs.associerComposante(codeB, acronyme);
        return "redirect:/batiments/" + codeB;
    }

    // Dissocier une composante d'un bâtiment
    @PostMapping("/{codeB}/dissocier/{acronyme}")
    public String dissocierComposante(@PathVariable("codeB") String codeB, @PathVariable("acronyme") String acronyme) {
        bs.dissocierComposante(codeB, acronyme);
        return "redirect:/batiments/" + codeB;
    }

}