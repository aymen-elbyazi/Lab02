package com.example.jpa.dao;

import com.example.jpa.entities.Utilisateur;

import javax.persistence.EntityManager;
import java.util.List;

public class UtilisateurDao extends GenericDao<Utilisateur> {

    public UtilisateurDao(EntityManager em) {
        super(Utilisateur.class, em);
    }

    /** Utilisateurs rattachés à la salle portant ce nom (jointure implicite u.salle). */
    public List<Utilisateur> findBySalleNom(String nomSalle) {
        return em.createQuery("SELECT u FROM Utilisateur u WHERE u.salle.nom = :nomSalle", Utilisateur.class)
                .setParameter("nomSalle", nomSalle)
                .getResultList();
    }

    /** Utilisateurs dont le nom contient le texte donné (exemple JPQL LIKE de l'étape 13). */
    public List<Utilisateur> findByNomContient(String texte) {
        return em.createQuery("SELECT u FROM Utilisateur u WHERE u.nom LIKE :pattern", Utilisateur.class)
                .setParameter("pattern", "%" + texte + "%")
                .getResultList();
    }
}
