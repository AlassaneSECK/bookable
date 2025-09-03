package org.example.bookable.resource;

import jakarta.validation.Valid;
import org.example.bookable.resource.dto.CreateResourceRequest;
import org.example.bookable.resource.dto.ResourceDto;
import org.example.bookable.resource.dto.UpdateResourceRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/api/resources")
public class ResourceController {
    private final ResourceService service;
    public ResourceController(ResourceService service) {this.service = service;}

    @PostMapping
    public ResponseEntity<ResourceDto> create(@Valid @RequestBody CreateResourceRequest req) {
        ResourceDto dto = service.create(req);
        return ResponseEntity.created(URI.create("/api/resources/" + dto.getId())).body(dto);
    }

    @GetMapping("/{id}")
    public ResourceDto get(@PathVariable Long id) {
        return service.get(id);
    }

    @GetMapping
    public Page<ResourceDto> list(
        @RequestParam(value = "q", required = false) String q,
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "10") int size){
        Pageable pageable = PageRequest.of(page, size, Sort.by("name").ascending());
        return service.list(q, pageable);
    }

    @PutMapping("/{id}")
    public ResourceDto update(@PathVariable Long id, @Valid @RequestBody UpdateResourceRequest req) {
        return service.update(id, req);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
