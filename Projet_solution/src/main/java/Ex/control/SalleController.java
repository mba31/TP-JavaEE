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
        model.addAttribute("batiments", bs.findAll());
        model.addAttribute("types", TypeSalle.values());

        return "newSalle";
    }

    // CREATE : enregistrement
    @PostMapping("/create")
    public String createSalle(@ModelAttribute Salle salle) {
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
        model.addAttribute("batiments", bs.findAll());
        model.addAttribute("types", TypeSalle.values());

        return "editSalle";
    }

    // UPDATE : enregistrement
    @PostMapping("/update/{numSalle}")
    public String updateSalle(
            @PathVariable("numSalle") String numSalle,
            @RequestParam("capacite") int capacite,
            @RequestParam("typeS") String typeS,
            @RequestParam("accessibilite") String accessibilite,
            @RequestParam("etage") String etage,
            @RequestParam("codeB") String codeB) {

        ss.updateSalle(
                numSalle, capacite, typeS,
                accessibilite, etage, codeB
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
}