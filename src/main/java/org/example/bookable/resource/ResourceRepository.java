package org.example.bookable.resource;

import org.example.bookable.resource.Entities.Resource;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

//Ici, on est dans Spring Data JPA → le but est de manipuler la table resources sans écrire moi-même les requêtes SQL.
//JpaRepository<T, ID> est une interface générique de Spring Data JPA.
//Permet de récupérer toute les méthodes CRUD
public interface ResourceRepository extends JpaRepository<Resource, Long> {
    //Vérifie si une ressource avec ce nom existe déjà, sans tenir compte de la casse
    //Spring génère un SELECT 1 FROM resources WHERE lower(name) = lower(?)
    //Spring lit le mot Name → il le relie directement à l’attribut name de ton entité Resource
    //vérifie unicité du nom
    boolean existsByNameIgnoreCase(String name);
    //Retourne tout les éléments contenant la chaine de caractère q en paramètre sous forme de page * se référer à l'image
    Page<Resource> findByNameContainingIgnoreCase(String q, Pageable pageable);
}
