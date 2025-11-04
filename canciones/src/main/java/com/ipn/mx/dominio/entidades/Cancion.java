package com.ipn.mx.dominio.entidades;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Entity
@Table(name = "canciones")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Cancion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_cancion")
    private Long idCancion;

    @Column(name = "titulo", nullable = false, length = 200)
    @NotBlank
    private String titulo;

    @Column(name = "album", length = 200)
    private String album;

    @Column(name = "ano")
    private Integer ano;

    @Column(name = "genero", length = 100)
    private String genero;

    // Referencia por id al artista (no relación JPA)
    @Column(name = "artista_id")
    private Long artistaId;
}