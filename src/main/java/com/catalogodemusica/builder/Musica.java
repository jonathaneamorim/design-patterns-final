package com.catalogodemusica.builder;

import lombok.*;

@Getter
@Setter
@Builder
@ToString
@AllArgsConstructor
public class Musica {
    private int id;
    private String titulo;
    private String artista;
    private String album;
    private String genero;
    private int ano;
}