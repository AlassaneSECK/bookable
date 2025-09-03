package org.example.bookable.resource.dto;

import jakarta.validation.constraints.*;

//DTO = Data tranfer objet
//JPA permet de représenter une table sql
//Nous ne voulons pas exposer directement l'entity ni la recevoir telle quelle du client
//Request DTOs pour les entrées et Response DTOs pour les sorties
public class CreateResourceRequest {
    @NotBlank
    private String name;

    @NotNull @Min(1)
    private Integer capacity;

    @Size(max = 255)
    private String location;

    public String getName() { return name; }
    public Integer getCapacity() { return capacity; }
    public String getLocation() { return location; }

    public void setName(String name) { this.name = name; }
    public void setCapacity(Integer capacity) { this.capacity = capacity; }
    public void setLocation(String location) { this.location = location; }
}
