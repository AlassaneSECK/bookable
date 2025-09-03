package org.example.bookable.resource.dto;

//ResourceDto est ce qui va être envoyé au client
public class ResourceDto {
    private Long id;
    private String name;
    private Integer capacity;
    private String location;

    public ResourceDto(Long id, String name, Integer capacity, String location) {
        this.id = id;
        this.name = name;
        this.capacity = capacity;
        this.location = location;
    }
    public Long getId() { return id; }
    public String getName() { return name; }
    public Integer getCapacity() { return capacity; }
    public String getLocation() { return location; }
}
