package org.example.bookable.resource;

import org.example.bookable.resource.Entities.Resource;
import org.example.bookable.resource.dto.CreateResourceRequest;
import org.example.bookable.resource.dto.ResourceDto;
import org.example.bookable.resource.dto.UpdateResourceRequest;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ResourceService {
    private final ResourceRepository repo;

    public ResourceService(ResourceRepository repo) {
        this.repo = repo;
    }

    private ResourceDto toDto(Resource r) {
        return new ResourceDto(r.getId(), r.getName(), r.getCapacity(), r.getLocation());
    }

    @Transactional
    public ResourceDto create(CreateResourceRequest req) {
        if (repo.existsByNameIgnoreCase(req.getName()))
            throw new IllegalArgumentException("Resource name already exists");
        Resource saved = repo.save(new Resource(req.getName(), req.getCapacity(), req.getLocation()));
        return toDto(saved);
    }

    @Transactional (readOnly = true)
    public ResourceDto get(Long id) {
        Resource r = repo.findById(id).orElseThrow(() -> new ResourceNotFoundException(id));
        return  toDto(r);
    }

    @Transactional(readOnly = true)
    public Page<ResourceDto> list(String q, Pageable pageable) {
        Page<Resource> p = (q == null || q.isBlank())
                ? repo.findAll(pageable)
                : repo.findByNameContainingIgnoreCase(q, pageable);
        return p.map(this::toDto);
    }

    @Transactional
    public ResourceDto update(Long id, UpdateResourceRequest req) {
        Resource r = repo.findById(id).orElseThrow(() -> new ResourceNotFoundException(id));

        if(!r.getName().equalsIgnoreCase(req.getName()) && repo.existsByNameIgnoreCase(req.getName()))
            throw new IllegalArgumentException("Resource name already exists");
        r.setName(req.getName());
        r.setCapacity(req.getCapacity());
        r.setLocation(req.getLocation());
        return toDto(r);
    }

    @Transactional
    public void delete(Long id) {
        if(!repo.existsById(id)) throw new ResourceNotFoundException(id);
        repo.deleteById(id);
    }
}
