package com.example.jpa.test;

import com.example.jpa.entities.Salle;
import com.example.jpa.entities.Utilisateur;
import com.example.jpa.service.ServiceGestion;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import javax.persistence.PersistenceException;
import java.util.Collections;
import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;

public class ServiceGestionTest {

    private ServiceGestion service;

    @Before
    public void setUp() {
        // create-drop : le schéma est recréé à l'ouverture et supprimé à la fermeture,
        // donc chaque test démarre avec une base vide (sinon les tests se mélangent,
        // car la base H2 en mémoire survit entre les tests avec DB_CLOSE_DELAY=-1).
        service = new ServiceGestion(Collections.singletonMap("hibernate.hbm2ddl.auto", "create-drop"));
    }

    @After
    public void tearDown() {
        service.fermer();
    }

    @Test
    public void testCreationEtRechercheSalle() {
        Salle salle = new Salle("Salle Test", 20);
        service.ajouterSalle(salle);

        assertNotNull("L'id doit être généré après persist", salle.getId());

        List<Salle> salles = service.listerSalles();
        assertFalse(salles.isEmpty());
        assertEquals("Salle Test", salles.get(0).getNom());
    }

    @Test
    public void testCreationUtilisateurAvecSalle() {
        Salle salle = new Salle("Salle B", 15);
        service.ajouterSalle(salle);

        Utilisateur utilisateur = new Utilisateur("Alice", "alice@example.com", salle);
        service.ajouterUtilisateur(utilisateur);

        List<Utilisateur> utilisateurs = service.listerUtilisateurs();
        assertFalse(utilisateurs.isEmpty());
        assertEquals("Alice", utilisateurs.get(0).getNom());
        assertEquals("Salle B", utilisateurs.get(0).getSalle().getNom());
    }

    @Test
    public void testRechercheUtilisateursParSalle() {
        Salle salle = new Salle("Salle C", 30);
        service.ajouterSalle(salle);

        service.ajouterUtilisateur(new Utilisateur("Bob", "bob@example.com", salle));
        service.ajouterUtilisateur(new Utilisateur("Carol", "carol@example.com", salle));

        List<Utilisateur> utilisateurs = service.utilisateursParSalle("Salle C");
        assertEquals(2, utilisateurs.size());
    }

    @Test
    public void testSallesAvecCapaciteMin() {
        service.ajouterSalle(new Salle("Petite", 5));
        service.ajouterSalle(new Salle("Moyenne", 20));
        service.ajouterSalle(new Salle("Grande", 50));

        assertEquals(2, service.sallesAvecCapaciteMin(20).size());
    }

    @Test(expected = PersistenceException.class)
    public void testNomDeSalleUnique() {
        service.ajouterSalle(new Salle("Salle Unique", 10));
        // même nom : la contrainte unique=true doit faire échouer l'insertion (rollback)
        service.ajouterSalle(new Salle("Salle Unique", 12));
    }
}
