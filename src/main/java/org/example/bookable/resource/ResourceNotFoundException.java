package org.example.bookable.resource;

public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(Long id) {
        super("Resource " + id + " not found");
    }
}
