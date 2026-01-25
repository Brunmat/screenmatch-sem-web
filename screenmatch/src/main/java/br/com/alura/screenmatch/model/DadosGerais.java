package br.com.alura.screenmatch.model;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record DadosGerais(@JsonAlias ("Title") String titulo,
                          @JsonAlias ({"totalSeasons","Season"}) Integer totalTemporadas,
                          @JsonAlias("imdbRating") String avaliacao,
                          @JsonAlias("Genre") String genero,
                          @JsonAlias("Director") String diretor,
                          @JsonAlias("Poster") String poster,
                          @JsonAlias("Actors") String elenco,
                          @JsonAlias("Plot") String sinopse) {
}
