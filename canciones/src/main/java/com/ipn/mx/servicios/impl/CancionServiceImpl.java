package com.ipn.mx.servicios.impl;

import com.ipn.mx.dominio.entidades.Cancion;
import com.ipn.mx.dominio.repositorios.CancionRepository;
import com.ipn.mx.servicios.CancionService;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class CancionServiceImpl implements CancionService {

    private final CancionRepository repo;

    public CancionServiceImpl(CancionRepository repo) {
        this.repo = repo;
    }

    @Override
    public List<Cancion> findAll() {
        return repo.findAll();
    }

    @Override
    public Optional<Cancion> findById(Long id) {
        return repo.findById(id);
    }

    @Override
    public Cancion save(Cancion cancion) {
        return repo.save(cancion);
    }

    @Override
    public Cancion update(Long id, Cancion cancion) {
        return repo.findById(id)
                .map(existing -> {
                    existing.setTitulo(cancion.getTitulo());
                    existing.setAlbum(cancion.getAlbum());
                    existing.setAno(cancion.getAno());
                    existing.setGenero(cancion.getGenero());
                    existing.setArtistaId(cancion.getArtistaId());
                    return repo.save(existing);
                })
                .orElseThrow(() -> new RuntimeException("Cancion no encontrada con id: " + id));
    }

    @Override
    public void deleteById(Long id) {
        repo.deleteById(id);
    }

    @Override
    public List<Cancion> findByArtist(Long artistaId) {
        return repo.findByArtistaId(artistaId);
    }

    @Override
    public List<Cancion> searchByTitle(String titulo) {
        return repo.findByTituloContainingIgnoreCase(titulo);
    }
}