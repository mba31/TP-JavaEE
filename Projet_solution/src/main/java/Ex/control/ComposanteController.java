package Ex.control;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import Ex.modele.Composante;
import Ex.service.IComposanteService;

@Controller
@RequestMapping("/composantes")
public class ComposanteController {

    private final IComposanteService cs;

    public ComposanteController(IComposanteService cs) {
        this.cs = cs;
    }

    // READ : liste
    @GetMapping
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
            @ModelAttribute Composante composante) {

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
            @RequestParam("nom") String nom,
            @RequestParam("responsable") String responsable) {

        cs.updateComposante(acronyme, nom, responsable);

        return "redirect:/composantes";
    }

    // DELETE
    @PostMapping("/delete/{acronyme}")
    public String deleteComposante(
            @PathVariable("acronyme") String acronyme) {

        cs.deleteComposante(acronyme);

        return "redirect:/composantes";
    }
}