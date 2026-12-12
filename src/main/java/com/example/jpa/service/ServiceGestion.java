package com.example.jpa.service;

import com.example.jpa.dao.SalleDao;
import com.example.jpa.dao.UtilisateurDao;
import com.example.jpa.entities.Salle;
import com.example.jpa.entities.Utilisateur;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/**
 * Couche métier : crée l'EntityManager et orchestre les DAO.
 * Penser à appeler fermer() à la fin pour libérer les ressources.
 */
public class ServiceGestion {

    private final EntityManagerFactory emf;
    private final EntityManager em;
    private final SalleDao salleDao;
    private final UtilisateurDao utilisateurDao;

    public ServiceGestion() {
        this(Collections.emptyMap());
    }

    /**
     * Permet de surcharger des propriétés de persistence.xml
     * (utilisé par les tests pour repartir d'une base vide à chaque test).
     */
    public ServiceGestion(Map<String, String> proprietes) {
        emf = Persistence.createEntityManagerFactory("gestionPU", proprietes);
        em = emf.createEntityManager();
        salleDao = new SalleDao(em);
        utilisateurDao = new UtilisateurDao(em);
    }

    public void fermer() {
        if (em.isOpen()) {
            em.close();
        }
        if (emf.isOpen()) {
            emf.close();
        }
    }

    public void ajouterSalle(Salle salle) {
        salleDao.create(salle);
    }

    public void ajouterUtilisateur(Utilisateur utilisateur) {
        utilisateurDao.create(utilisateur);
    }

    public List<Salle> listerSalles() {
        return salleDao.findAll();
    }

    public List<Utilisateur> listerUtilisateurs() {
        return utilisateurDao.findAll();
    }

    public List<Utilisateur> utilisateursParSalle(String nomSalle) {
        return utilisateurDao.findBySalleNom(nomSalle);
    }

    public List<Salle> sallesAvecCapaciteMin(int capaciteMin) {
        return salleDao.findByCapaciteMin(capaciteMin);
    }
}
