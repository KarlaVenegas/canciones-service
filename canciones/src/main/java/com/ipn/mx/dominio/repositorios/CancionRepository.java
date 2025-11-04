package com.ipn.mx.dominio.repositorios;

import com.ipn.mx.dominio.entidades.Cancion;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CancionRepository extends JpaRepository<Cancion, Long> {
    List<Cancion> findByArtistaId(Long artistaId);
    List<Cancion> findByTituloContainingIgnoreCase(String titulo);
}