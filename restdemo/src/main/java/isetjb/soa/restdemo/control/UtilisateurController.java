package isetjb.soa.restdemo.control;

import java.util.Optional;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import isetjb.soa.restdemo.dataaccess.UtilisateurDAO;
import isetjb.soa.restdemo.model.Utilisateur;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/utilisateurs")
public class UtilisateurController {

    private final UtilisateurDAO userDAO;

    public UtilisateurController(UtilisateurDAO userDAO) {
        this.userDAO = userDAO;
    }

    @GetMapping({"", "/"})
    public Iterable<Utilisateur> getListeUtilisateurs() {
        return userDAO.findAll();
    }

    @GetMapping("/{login}")
    public Utilisateur getDetailsUtilisateur(@PathVariable final String login) {
        Optional<Utilisateur> utlBox = userDAO.findById(login);
        if (utlBox.isPresent()) {
            return utlBox.get();
        } else {
            return null;
        }
    }

    @PostMapping({"", "/"})
    public Utilisateur insererUtilisateur(@RequestBody Utilisateur utilisateur) {
        return userDAO.save(utilisateur);
    }

    @PutMapping({"", "/"})
    public Utilisateur mettreAJourUtilisateur(@RequestBody Utilisateur utilisateur) {
        Optional<Utilisateur> utlBox = userDAO.findById(utilisateur.getLogin());
        if (utlBox.isPresent()) {
            Utilisateur currentUtilisateur = utlBox.get();
            currentUtilisateur.setPwd(utilisateur.getPwd());
            currentUtilisateur.setMail(utilisateur.getMail());
            userDAO.save(currentUtilisateur);
            return currentUtilisateur;
        } else {
            return null;
        }
    }

    @DeleteMapping("/{login}")
    public void supprimerUtilisateur(@PathVariable("login") final String login) {
        userDAO.deleteById(login);
    }
}
