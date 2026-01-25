package br.com.alura.screenmatch.model;

import br.com.alura.screenmatch.service.ConsultaChatGPT;
import com.fasterxml.jackson.annotation.JsonAlias;
import jakarta.persistence.*;
import jdk.jfr.Enabled;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.OptionalDouble;
@Entity
@Table (name = "Series")

public class Serie {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @Column(unique = true)
   private String titulo;
    private Integer totalTemporadas;
    private double avaliacao;
    @Enumerated(EnumType.STRING)
    private Categoria genero;
    private String diretor;
    private String poster;
    private String elenco;
    private String sinopse;
    @Transient
    private List<Episodio> episodios = new ArrayList<>();

    public Serie(){}
    public Serie(DadosGerais dadosGerais){
        this.titulo = dadosGerais.titulo();
        this.totalTemporadas = dadosGerais.totalTemporadas();
        try{
            this.avaliacao = OptionalDouble.of(Double.valueOf(dadosGerais.avaliacao())).orElse(0);
        }catch (NullPointerException | NumberFormatException e){
            this.avaliacao = 0;

        }
        this.genero = Categoria.fromString(dadosGerais.genero().split(",")[0].trim());
        this.diretor = dadosGerais.diretor();
        this.poster = dadosGerais.poster();
        this.elenco = dadosGerais.elenco();
        this.sinopse = ConsultaChatGPT.obterTraducao(dadosGerais.sinopse().trim());
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public Integer getTotalTemporadas() {
        return totalTemporadas;
    }

    public void setTotalTemporadas(Integer totalTemporadas) {
        this.totalTemporadas = totalTemporadas;
    }

    public double getAvaliacao() {
        return avaliacao;
    }

    public void setAvaliacao(double avaliacao) {
        this.avaliacao = avaliacao;
    }

    public Categoria getGenero() {
        return genero;
    }

    public void setGenero(Categoria genero) {
        this.genero = genero;
    }

    public String getDiretor() {
        return diretor;
    }

    public void setDiretor(String diretor) {
        this.diretor = diretor;
    }

    public String getPoster() {
        return poster;
    }

    public void setPoster(String poster) {
        this.poster = poster;
    }

    public String getElenco() {
        return elenco;
    }

    public void setElenco(String elenco) {
        this.elenco = elenco;
    }

    public String getSinopse() {
        return sinopse;
    }

    public void setSinopse(String sinopse) {
        this.sinopse = sinopse;
    }

    @Override
    public String toString() {
        return "titulo='" + titulo + '\'' +
                ", totalTemporadas=" + totalTemporadas +
                ", avaliacao=" + avaliacao +
                ", genero=" + genero +
                ", diretor='" + diretor + '\'' +
                ", poster='" + poster + '\'' +
                ", elenco='" + elenco + '\'' +
                ", sinopse='" + sinopse + '\'' +
                '}';
    }
}
