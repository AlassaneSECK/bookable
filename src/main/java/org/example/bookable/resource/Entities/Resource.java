package org.example.bookable.resource.Entities;

import jakarta.persistence.*;

@Entity //permet de mapper la classe en une table SQL
@Table(name = "resources") //precise le nom de la table sinon il aurait choisit le nom de la classe en lowercase
public class Resource {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String name;

    @Column(nullable = false)
    private Integer capacity;

    @Column(length = 255)
    private String location;

    //Constructeur vide → obligatoire pour que JPA puisse instancier la classe quand il lit depuis la DB.
    public Resource() {}
    public Resource(String name, Integer capacity, String location) {
        this.name = name;
        this.capacity = capacity;
        this.location = location;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public Integer getCapacity() { return capacity; }
    public String getLocation() { return location; }

    public void setId(Long id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setCapacity(Integer capacity) { this.capacity = capacity; }
    public void setLocation(String location) { this.location = location; }
}
