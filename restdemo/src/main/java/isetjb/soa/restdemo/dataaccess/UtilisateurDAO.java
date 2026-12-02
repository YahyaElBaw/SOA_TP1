package isetjb.soa.restdemo.dataaccess;

import isetjb.soa.restdemo.model.Utilisateur;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UtilisateurDAO extends JpaRepository<Utilisateur, String> {
}
