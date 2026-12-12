# TP 2 : Gestion des entités Salle et Utilisateur avec JPA et Hibernate

Projet Maven (Java 11, Hibernate 5.6, H2 en mémoire, JUnit 4), sans EJB : transactions gérées à la main.

## Structure

```
src/main/java/com/example/jpa/
  entities/   Salle, Utilisateur (@ManyToOne vers Salle)
  dao/        GenericDao<T> (CRUD), SalleDao, UtilisateurDao (requêtes JPQL)
  service/    ServiceGestion (couche métier)
  App.java    démo console
src/main/resources/META-INF/persistence.xml   unité "gestionPU"
src/test/java/com/example/jpa/test/ServiceGestionTest.java
```

## Lancer

```
mvn test                       # 5 tests JUnit
mvn compile exec:java          # démo console (App)
```

## Écarts par rapport à l'énoncé

- `hibernate-core` au lieu de `hibernate-entitymanager` : depuis Hibernate 5.2 le second a été fusionné dans le premier (même version 5.6.15.Final).
- Les tests ouvrent l'unité avec `hibernate.hbm2ddl.auto=create-drop` : chaque test repart d'une base vide. Avec `update` seul, la base H2 en mémoire (DB_CLOSE_DELAY=-1) garde les données des tests précédents et `get(0)` peut renvoyer une autre salle.
- Ajouts : `findByNomContient` (exemple LIKE de l'étape 13), `sallesAvecCapaciteMin` dans le service, deux tests de plus (capacité minimale, nom de salle unique).
