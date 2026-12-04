package Ex.control;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class AccesRefuseController {

    // @RequestMapping (et non @GetMapping) : accepte GET ET POST.
    // Si l'action refusée était un POST (ex : bouton Supprimer),
    // Spring Security transmet la requête ici en conservant la méthode POST.
    @RequestMapping("/acces-refuse")
    public String accesRefuse() {
        return "acces-refuse";
    }
}