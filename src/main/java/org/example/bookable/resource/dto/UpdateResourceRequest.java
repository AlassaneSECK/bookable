package org.example.bookable.resource.dto;

import jakarta.validation.constraints.*;

public class UpdateResourceRequest {
    @NotBlank
    private String name;

    @NotNull
    @Min(1)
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
