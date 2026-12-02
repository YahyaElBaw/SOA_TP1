package isetjb.soa.restclientdemo.control;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;

import isetjb.soa.restclientdemo.dataaccess.UtilisateurProxy;
import isetjb.soa.restclientdemo.model.Utilisateur;

@Controller
public class UtilisateurController {

    private final UtilisateurProxy utilisateurProxy;

    public UtilisateurController(UtilisateurProxy utilisateurProxy) {
        this.utilisateurProxy = utilisateurProxy;
    }

    @GetMapping({"/", "/utilisateurs"})
    public String getListeUtilisateurs(Model model) {
        model.addAttribute("utilisateurs", utilisateurProxy.getListeUtilisateurs());
        return "PageListeUtilisateurs.html";
    }

    @GetMapping("/modifier_utilisateur/{login}")
    public String modifierUtilisateur(@PathVariable final String login, Model model) {
        Utilisateur ut = utilisateurProxy.getDetailsUtilisateur(login);
        model.addAttribute("utilisateur", ut);
        return "Forme_Details-Modification_Utilisateur.html";
    }

    @GetMapping("/ajouter_utilisateur")
    public String creerUtilisateur(Model model) {
        Utilisateur u = new Utilisateur();
        model.addAttribute("utilisateur", u);
        return "Forme_Ajout_Utilisateur.html";
    }

    @GetMapping("/supprimer_utilisateur/{login}")
    public ModelAndView supprimerUtilisateur(@PathVariable final String login) {
        utilisateurProxy.supprimerUtilisateur(login);
        return new ModelAndView("redirect:/utilisateurs");
    }

    @PostMapping("/majUtilisateur")
    public ModelAndView majUtilisateur(@ModelAttribute Utilisateur utilisateur) {
        utilisateurProxy.mettreAJourUtilisateur(utilisateur);
        return new ModelAndView("redirect:/utilisateurs");
    }

    @PostMapping("/insererUtilisateur")
    public String insererUtilisateur(@ModelAttribute Utilisateur utilisateur) {
        utilisateurProxy.insererUtilisateur(utilisateur);
        return "redirect:/utilisateurs";
    }
}
