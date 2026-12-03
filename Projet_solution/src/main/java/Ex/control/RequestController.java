package Ex.control;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import Ex.service.ICampusCapacity;
import org.springframework.web.bind.annotation.RequestParam;
import Ex.service.ICampusService;
import Ex.service.IBatimentService;
import Ex.service.IComposanteCapacity;
import Ex.service.IComposanteService;

@Controller
@RequestMapping ("/requetes")
public class RequestController {

    private final ICampusCapacity campusCap;
    private final IComposanteCapacity compCap;
    private final ICampusService cs;
    private final IBatimentService bs;
    private final IComposanteService compS;

    public RequestController(ICampusCapacity campusCap, IComposanteCapacity compCap,
                             ICampusService cs, IBatimentService bs, IComposanteService compS) {
        this.campusCap = campusCap;
        this.compCap = compCap;
        this.cs = cs;
        this.bs = bs;
        this.compS = compS;
    }

    @GetMapping
    public String afficherRequetes(
        @RequestParam(value = "nomC", required = false) String nomC,
        @RequestParam(value = "codeB", required = false) String codeB,
        @RequestParam(value = "acronyme", required = false) String acronyme,
        Model model) {

        // requêtes générales (sans paramètres)
        model.addAttribute("batimentsParCampus", campusCap.nombreBatimentsParCampus());
        model.addAttribute("sallesParCampus", campusCap.nombreSallesParCampus());
        model.addAttribute("nbSallesTdPmr", campusCap.compterSallesTDPMR());
        model.addAttribute("amphisTriolet", campusCap.amphiTriolet());

        // liste des campus pour la liste déroulante
        model.addAttribute("tousLesCampus", cs.findAll());

        // requêtes sur un campus choisi
        if (nomC != null && !nomC.isBlank()) {
            model.addAttribute("nomC", nomC);
            model.addAttribute("capaciteCampus", campusCap.capaciteCampus(nomC));
            model.addAttribute("groupesCampus", campusCap.nombreGroupesCampus(nomC));
            model.addAttribute("groupesCoursCampus", campusCap.nombreGroupesCoursCampus(nomC));
            model.addAttribute("sallesPmrCampus", campusCap.sallesAccessiblesCampus(nomC));
        }

        // liste des bâtiments pour la liste déroulante
        model.addAttribute("tousLesBatiments", bs.findAll());

        // requêtes sur un bâtiment choisi
        if (codeB != null && !codeB.isBlank()) {
            model.addAttribute("codeB", codeB);
            model.addAttribute("capaciteBatiment", campusCap.capaciteBatiment(codeB));
            model.addAttribute("groupesBatiment", campusCap.nombreGroupesBatiment(codeB));
            model.addAttribute("groupesCoursBatiment", campusCap.nombreGroupesCoursBatiment(codeB));
        }


        // liste des composantes pour la liste déroulante
        model.addAttribute("toutesLesComposantes", compS.findAll());

        // requêtes sur une composante choisie
        if (acronyme != null && !acronyme.isBlank()) {
            model.addAttribute("acronyme", acronyme);
            model.addAttribute("nbSallesComposante", compCap.compterSalles(acronyme));
            model.addAttribute("capaciteComposante", compCap.calculerCapacite(acronyme));
            model.addAttribute("sallesParType", compCap.compterSallesParType(acronyme));
            model.addAttribute("sallesPmrComposante", compCap.listerSallesPMR(acronyme));
            model.addAttribute("sallesComposante", compCap.listerSalles(acronyme));
        }

        return "requetes";
    }

}
