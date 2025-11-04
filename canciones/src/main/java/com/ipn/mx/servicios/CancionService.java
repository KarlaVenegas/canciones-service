package com.ipn.mx.servicios;

import com.ipn.mx.dominio.entidades.Cancion;
import java.util.List;
import java.util.Optional;

public interface CancionService {
    List<Cancion> findAll();
    Optional<Cancion> findById(Long id);
    Cancion save(Cancion cancion);
    Cancion update(Long id, Cancion cancion);
    void deleteById(Long id);
    List<Cancion> findByArtist(Long artistaId);
    List<Cancion> searchByTitle(String titulo);
}