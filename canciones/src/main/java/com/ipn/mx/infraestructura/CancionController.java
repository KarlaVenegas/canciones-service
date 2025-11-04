package com.ipn.mx.infraestructura;

import com.ipn.mx.dominio.entidades.Cancion;
import com.ipn.mx.servicios.CancionService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/songs")
@CrossOrigin(origins = "*")
public class CancionController {

    private final CancionService service;

    public CancionController(CancionService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<Cancion>> all() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Cancion> get(@PathVariable Long id) {
        return service.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Cancion> create(@Valid @RequestBody Cancion c) {
        Cancion saved = service.save(c);
        return ResponseEntity.created(URI.create("/api/songs/" + saved.getIdCancion())).body(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Cancion> update(@PathVariable Long id, @Valid @RequestBody Cancion input) {
        try {
            Cancion updated = service.update(id, input);
            return ResponseEntity.ok(updated);
        } catch (RuntimeException ex) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/artist/{artistId}")
    public ResponseEntity<List<Cancion>> byArtist(@PathVariable("artistId") Long artistId) {
        return ResponseEntity.ok(service.findByArtist(artistId));
    }

    @GetMapping("/search")
    public ResponseEntity<List<Cancion>> search(@RequestParam("q") String q) {
        return ResponseEntity.ok(service.searchByTitle(q));
    }
}