package isetjb.soa.restclientdemo.dataaccess;

import java.util.Arrays;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import isetjb.soa.restclientdemo.model.Utilisateur;

@Component
public class UtilisateurProxy {

    static final String baseApiUrl = "http://localhost:8099";

    public Iterable<Utilisateur> getListeUtilisateurs() {
        RestTemplate restTemplate = new RestTemplate();
        ResponseEntity<Utilisateur[]> rps = restTemplate.exchange(
                baseApiUrl + "/utilisateurs",
                HttpMethod.GET,
                null,
                Utilisateur[].class);

        return Arrays.asList(rps.getBody());
    }

    public Utilisateur getDetailsUtilisateur(String login) {
        RestTemplate restTemplate = new RestTemplate();
        ResponseEntity<Utilisateur> rps = restTemplate.exchange(
                baseApiUrl + "/utilisateurs/" + login,
                HttpMethod.GET,
                null,
                Utilisateur.class);

        return rps.getBody();
    }

    public Utilisateur insererUtilisateur(Utilisateur u) {
        RestTemplate restTemplate = new RestTemplate();
        HttpEntity<Utilisateur> request = new HttpEntity<Utilisateur>(u);
        ResponseEntity<Utilisateur> response = restTemplate.exchange(
                baseApiUrl + "/utilisateurs",
                HttpMethod.POST,
                request,
                Utilisateur.class);

        return response.getBody();
    }

    public Utilisateur mettreAJourUtilisateur(Utilisateur u) {
        RestTemplate restTemplate = new RestTemplate();
        HttpEntity<Utilisateur> request = new HttpEntity<Utilisateur>(u);
        ResponseEntity<Utilisateur> response = restTemplate.exchange(
                baseApiUrl + "/utilisateurs",
                HttpMethod.PUT,
                request,
                Utilisateur.class);

        return response.getBody();
    }

    public void supprimerUtilisateur(String login) {
        RestTemplate restTemplate = new RestTemplate();
        restTemplate.exchange(
                baseApiUrl + "/utilisateurs/" + login,
                HttpMethod.DELETE,
                null,
                Void.class);
    }
}
