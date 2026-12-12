package com.example.jpa;

import com.example.jpa.entities.Salle;
import com.example.jpa.entities.Utilisateur;
import com.example.jpa.service.ServiceGestion;

/** Petite démo console : crée des salles et des utilisateurs puis affiche les recherches. */
public class App {

    public static void main(String[] args) {
        ServiceGestion service = new ServiceGestion();
        try {
            Salle a = new Salle("Salle A", 10);
            Salle b = new Salle("Salle B", 40);
            service.ajouterSalle(a);
            service.ajouterSalle(b);

            service.ajouterUtilisateur(new Utilisateur("Jean Dupont", "jean@example.com", a));
            service.ajouterUtilisateur(new Utilisateur("Sara Alaoui", "sara@example.com", b));
            service.ajouterUtilisateur(new Utilisateur("Yassine Karimi", "yassine@example.com", b));

            System.out.println("\n--- Toutes les salles ---");
            service.listerSalles().forEach(System.out::println);

            System.out.println("\n--- Tous les utilisateurs ---");
            service.listerUtilisateurs().forEach(System.out::println);

            System.out.println("\n--- Salles d'au moins 20 places ---");
            service.sallesAvecCapaciteMin(20).forEach(System.out::println);

            System.out.println("\n--- Utilisateurs de la Salle B ---");
            service.utilisateursParSalle("Salle B").forEach(System.out::println);
        } finally {
            service.fermer();
        }
    }
}
