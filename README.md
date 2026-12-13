# biblio-gestion

Application web de gestion de bibliothèque : recherche de livres,
localisation sur place, comptes, emprunts et retours.

## Technologies
Java, Spring Boot, Spring Data JPA, PostgreSQL, Thymeleaf, Pico CSS.

## Lancer le projet en local
1. Copier `.env.sample` en `.env` et renseigner le mot de passe de la base.
2. Créer la base PostgreSQL `biblio_gestion`.
3. Lancer `mvn spring-boot:run`.