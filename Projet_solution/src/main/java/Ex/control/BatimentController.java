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

@Controller
@RequestMapping("/batiments")
public class BatimentController {

    private final IBatimentService bs;
    private final ICampusService cs;

    public BatimentController(IBatimentService bs, ICampusService cs) {
        this.bs = bs;
        this.cs = cs;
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
    public String createBatiment(@ModelAttribute Batiment batiment) {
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
    public String updateBatiment(@PathVariable("codeB") String codeB, @RequestParam("anneeC") int anneeC, @RequestParam("nomCampus") String nomCampus) {

        bs.updateBatiment(codeB, anneeC, nomCampus);

        return "redirect:/batiments";
    }

    // DELETE : supprimer un bâtiment
    @PostMapping("/delete/{codeB}")
    public String deleteBatiment(@PathVariable("codeB") String codeB) {
        bs.deleteBatiment(codeB);
        return "redirect:/batiments";
    }
    
    
    
    
}