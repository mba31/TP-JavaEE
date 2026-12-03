package Ex.control;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import Ex.modele.Composante;
import Ex.service.IComposanteService;

import Ex.service.IBatimentService;
import jakarta.validation.Valid;
import org.springframework.validation.BindingResult;

@Controller
@RequestMapping("/composantes")
public class ComposanteController {

    private final IComposanteService cs;
    private final IBatimentService bs;

    public ComposanteController(IComposanteService cs, IBatimentService bs) {
        this.cs = cs;
        this.bs = bs;
    }

    // READ : liste
    @GetMapping({"", "/"})
    public String listeComposantes(Model model) {

        model.addAttribute("composantes", cs.findAll());

        return "composantes"; 
    }

    // READ : détails
    @GetMapping("/{acronyme}")
    public String afficheComposante(
            @PathVariable("acronyme") String acronyme,
            Model model) {

        Composante composante = cs.composanteParId(acronyme)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Composante introuvable."
                ));

        model.addAttribute("composante", composante);
        model.addAttribute("batiments",
                cs.batimentsParComposante(acronyme));
        model.addAttribute("tousLesBatiments", bs.findAll());

        return "afficheComposante";
    }

    // CREATE : formulaire
    @GetMapping("/new")
    public String showCreateForm(Model model) {

        model.addAttribute("composante", new Composante());

        return "newComposante";
    }

    // CREATE : enregistrement
    @PostMapping("/create")
    public String createComposante(
            @Valid @ModelAttribute("composante") Composante composante,
            BindingResult result) {

        // Règle métier : l'acronyme ne doit pas déjà exister
        if (!result.hasFieldErrors("acronyme")
                && cs.composanteParId(composante.getAcronyme()).isPresent()) {
            result.rejectValue("acronyme", "doublon", "Cette composante existe déjà.");
        }

        // Erreurs de validation : on réaffiche le formulaire
        if (result.hasErrors()) {
            return "newComposante";
        }

        cs.createComposante(composante);

        return "redirect:/composantes";
    }

    // UPDATE : formulaire
    @GetMapping("/edit/{acronyme}")
    public String showEditForm(
            @PathVariable("acronyme") String acronyme,
            Model model) {

        Composante composante = cs.composanteParId(acronyme)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Composante introuvable."
                ));

        model.addAttribute("composante", composante);

        return "editComposante";
    }

    // UPDATE : enregistrement
    @PostMapping("/update/{acronyme}")
    public String updateComposante(
            @PathVariable("acronyme") String acronyme,
            @Valid @ModelAttribute("composante") Composante composante,
            BindingResult result) {

        // Erreurs de validation : on réaffiche le formulaire
        if (result.hasErrors()) {
            return "editComposante";
        }

        cs.updateComposante(acronyme, composante.getNom(), composante.getResponsable());

        return "redirect:/composantes";
    }

    // DELETE
    @PostMapping("/delete/{acronyme}")
    public String deleteComposante(
            @PathVariable("acronyme") String acronyme) {

        cs.deleteComposante(acronyme);

        return "redirect:/composantes";
    }
    
 // Associer un bâtiment à une composante
    @PostMapping("/{acronyme}/associer")
    public String associerBatiment(
            @PathVariable("acronyme") String acronyme,
            @RequestParam("codeB") String codeB) {

        bs.associerComposante(codeB, acronyme);

        return "redirect:/composantes/" + acronyme;
    }


    // Dissocier un bâtiment d'une composante
    @PostMapping("/{acronyme}/dissocier/{codeB}")
    public String dissocierBatiment(
            @PathVariable("acronyme") String acronyme,
            @PathVariable("codeB") String codeB) {

        bs.dissocierComposante(codeB, acronyme);

        return "redirect:/composantes/" + acronyme;
    }
}