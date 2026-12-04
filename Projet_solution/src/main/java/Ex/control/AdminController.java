package Ex.control;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import Ex.dto.dto.UtilisateurForm;
import Ex.modele.Role;
import Ex.service.IUtilisateurService;
import jakarta.validation.Valid;

import java.security.Principal;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/admin/utilisateurs")      // protégé par la règle /admin/** (ADMIN uniquement)
public class AdminController {

    private final IUtilisateurService us;

    public AdminController(IUtilisateurService us) {
        this.us = us;
    }

    // READ : liste des comptes + formulaire de création vide
    @GetMapping
    public String listeUtilisateurs(Model model) {
        model.addAttribute("utilisateurForm", new UtilisateurForm());
        remplirPage(model);
        return "adminUtilisateurs";
    }

    // CREATE : enregistrement d'un nouveau compte
    @PostMapping("/create")
    public String creerUtilisateur(
            @Valid @ModelAttribute("utilisateurForm") UtilisateurForm form,
            BindingResult result,
            Model model,
            RedirectAttributes redirectAttributes) {

        // Les deux mots de passe doivent être identiques
        if (form.getMotDePasse() != null
                && !form.getMotDePasse().equals(form.getConfirmation())) {
            result.rejectValue("confirmation", "different",
                    "Les deux mots de passe ne sont pas identiques.");
        }

        // Règle métier : le login ne doit pas déjà exister
        if (!result.hasFieldErrors("login") && us.existe(form.getLogin())) {
            result.rejectValue("login", "doublon", "Ce login existe déjà.");
        }

        // Erreurs : on réaffiche la page avec les messages (et la liste des comptes)
        if (result.hasErrors()) {
            remplirPage(model);
            return "adminUtilisateurs";
        }

        us.creer(form.getLogin(), form.getMotDePasse(), form.getRole());

        // Message de succès affiché APRÈS la redirection
        redirectAttributes.addFlashAttribute("succes",
                "Le compte '" + form.getLogin() + "' a été créé.");

        return "redirect:/admin/utilisateurs";
    }

        // UPDATE : changer le rôle d'un compte
    @PostMapping("/{login}/role")
    public String changerRole(
            @PathVariable("login") String login,
            @RequestParam("role") Role role,
            Principal principal,
            RedirectAttributes redirectAttributes) {

        try {
            us.changerRole(login, role, principal.getName());
            redirectAttributes.addFlashAttribute("succes",
                    "Le rôle de '" + login + "' est maintenant " + role + ".");
        } catch (IllegalStateException e) {
            // Règle métier refusée par le service (propre compte, dernier admin…)
            redirectAttributes.addFlashAttribute("erreur", e.getMessage());
        }

        return "redirect:/admin/utilisateurs";
    }

    // DELETE : supprimer un compte
    @PostMapping("/{login}/delete")
    public String supprimerUtilisateur(
            @PathVariable("login") String login,
            Principal principal,
            RedirectAttributes redirectAttributes) {

        try {
            us.supprimer(login, principal.getName());
            redirectAttributes.addFlashAttribute("succes",
                    "Le compte '" + login + "' a été supprimé.");
        } catch (IllegalStateException e) {
            redirectAttributes.addFlashAttribute("erreur", e.getMessage());
        }

        return "redirect:/admin/utilisateurs";
    }

    // Données communes à la page : liste des comptes et liste des rôles
    private void remplirPage(Model model) {
        model.addAttribute("utilisateurs", us.findAll());
        model.addAttribute("roles", Role.values());
    }
}