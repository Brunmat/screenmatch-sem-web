package br.com.alura.screenmatch.principal;

import br.com.alura.screenmatch.model.*;
import br.com.alura.screenmatch.repository.SerieRepository;
import br.com.alura.screenmatch.service.ConsumoApi;
import br.com.alura.screenmatch.service.ConverteDados;

import java.util.*;
import java.util.stream.Collectors;


public class Principal {
    private Scanner leitor = new Scanner(System.in);

    private ConsumoApi consumoApi = new ConsumoApi();

    private ConverteDados conversor = new ConverteDados();


    private final String ENDERECO = "https://www.omdbapi.com/?t=";

    private final  String API_KEY = "&apikey=1093fa3b";

    private List<DadosGerais> dadosSerieProcura = new ArrayList<>();

    private SerieRepository repositorio;

    public Principal(SerieRepository repositorio) {
        this.repositorio = repositorio;
    }



    public void exibeMenu() {
        Scanner leitor = new Scanner(System.in);
        String menuInicial = """
                1 - Buscar Série
                2 - Buscar Episódios
                3 - Listar Séries buscadas
                4 - Dados gerais da série
                
                0 - sair
                """;

        var menuOp = -1;
        while (menuOp != 0) {
            System.out.println(menuInicial);
            menuOp = leitor.nextInt();
            leitor.nextLine();

            switch (menuOp) {
                case 1:
                    buscarSerie();
                    break;
                case 2:
                    buscarEpisodio();
                    break;

                case 3:
                    listarSeriesBuscadas();
                    break;
                case 4:
                    dadosGerais();
                    break;
                case 0:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção inválida.");
            }


//
//                System.out.println("Digite o nome da série para busca :\n");
//
//                var nomeSerie = leitor.nextLine();
//                var json = consumoApi.obterDados(ENDERECO + nomeSerie.replace(" ", "+") + API_KEY);
//                DadosSerie dados = conversor.obterDados(json, DadosSerie.class);
//                System.out.println(dados);
//
//                List<DadosTemporadas> temporadas = new ArrayList<>();
//
//                for (int i = 1; i <= dados.totalTemporadas(); i++) {
//                    json = consumoApi.obterDados(ENDERECO + nomeSerie.replace(" ", "+") + "&season=" + i + API_KEY);
//                    DadosTemporadas dadosTemporadas = conversor.obterDados(json, DadosTemporadas.class);
//                    temporadas.add(dadosTemporadas);
//
//                }
//                temporadas.forEach(System.out::println);


//        for ( int i = 0 ; i < dados.totalTemporadas(); i++){
//            List<DadosEpisodios> episodiosTemporadas = temporadas.get(i).episodios();
//            for ( int j = 0 ; j < episodiosTemporadas.size(); j++){
//                System.out.println(episodiosTemporadas.get(j).titulo());                // a função lambda abaixo faz a mesma coisa que esse for each
//            }

//        temporadas.forEach(t -> t.episodios().forEach(e -> System.out.println(e.titulo())));
//
//            List<DadosEpisodios> dadosEpisodios = temporadas.stream()
//                    .flatMap(t -> t.episodios().stream())
//                    .collect(Collectors.toList());
//
//            System.out.println("Top 5 episodios : \n");
//            dadosEpisodios.stream()
//                    .filter(e -> !e.avaliacao().equalsIgnoreCase("N/A"))
//                    .sorted(Comparator.comparing(DadosEpisodios::avaliacao).reversed())
//                    .limit(5)
//                    .forEach(System.out::println);
//
//            List<Episodio> episodios = temporadas.stream()
//                    .flatMap(t -> t.episodios().stream()
//                            .map(d -> new Episodio(t.numero(), d)))
//                    .collect(Collectors.toList());
//
//            episodios.forEach(System.out::println);
//
//            System.out.println("Digite um trecho do titulo do episódio que você quer encontrar :");
//            CharSequence trechoDoTitulo = leitor.nextLine().toLowerCase();
//
//            Optional<Episodio> episodioBuscado = episodios.stream()
//                    .filter(e -> e.getTitulo().toLowerCase().contains(trechoDoTitulo))
//                    .findFirst();
//
//            if (episodioBuscado.isPresent()) {
//                System.out.println("O episódio buscado é dá : \n" + episodioBuscado.get().getTemporada() + " temporada.");
//                System.out.println("É o episodio de numero : " + episodioBuscado.get().getNumeroEpisodio());
//            } else {
//                System.out.println("O episodio buscado não existe.");
//            }
//
//
//            Map<Integer, Double> avaliacaoPorTemporada;
//            avaliacaoPorTemporada = episodios.stream()
//                    .filter(e -> e.getAvaliacao() != null && e.getAvaliacao() > 0.0)
//                    .collect(Collectors.groupingBy(Episodio::getTemporada, Collectors.averagingDouble(Episodio::getAvaliacao)));
//
//            System.out.println(avaliacaoPorTemporada);
//
//            DoubleSummaryStatistics est = episodios.stream()
//                    .filter(e -> e.getAvaliacao() != null && e.getAvaliacao() > 0.0)
//                    .collect(Collectors.summarizingDouble(Episodio::getAvaliacao));
//
//            System.out.println(est);
//            System.out.println("Numero total de episódios : " + est.getCount());
//            System.out.println("Média geral da série : " + est.getAverage());
//            System.out.println("Maior avaliação dada em um episódio : " + est.getMax());
//            System.out.println("Menor avaliação dada em um episódio : " + est.getMin());

//        System.out.println("Apartir de qual ano você gostaria de ver episodios?");
//        var ano = leitor.nextInt();
//        leitor.nextLine();
//
//        LocalDate dataBusca = LocalDate.of(ano,1,1);
//        DateTimeFormatter formatador = DateTimeFormatter.ofPattern("dd/MM/yyyy");
//        episodios.stream()
//                .filter(e -> e.getDataDeLancamento() != null && e.getDataDeLancamento().isAfter(dataBusca))
//                .forEach(e -> System.out.println("Temporada : " + e.getTemporada() +
//                " Episodio: " + e.getTitulo() +
//                        " Data de lançamento : " + e.getDataDeLancamento().format(formatador)));
//
//
//        List<Integer> numeros10 = Arrays.asList(1,2,3,4,5,6,7,8,9,10);
//
//        int filteredNumeros10 = numeros10.stream()
//                        .map(n -> n*2)
//                    .reduce(0,(total,numero) -> total + numero);
//
//
//
//        System.out.println(filteredNumeros10);


        }
    }

    private void listarSeriesBuscadas() {

        List<Serie> series = new ArrayList<>();
        series = repositorio.findAll();

        series.stream()
                .sorted(Comparator.comparing(Serie::getGenero))
                .forEach(System.out::println);
 // agrupado em ordem alfabética por genero ^

    }

    private void buscarEpisodio() {
        System.out.println("Digite o nome da série para busca :\n");

        var nomeSerie = leitor.nextLine();
        var json = consumoApi.obterDados(ENDERECO + nomeSerie.replace(" ", "+") + API_KEY);
        DadosSerie dados = conversor.obterDados(json, DadosSerie.class);
        System.out.println(dados);

        List<DadosTemporadas> temporadas = new ArrayList<>();

        for (int i = 1; i <= dados.totalTemporadas(); i++) {
            json = consumoApi.obterDados(ENDERECO + nomeSerie.replace(" ", "+") + "&season=" + i + API_KEY);
            DadosTemporadas dadosTemporadas = conversor.obterDados(json, DadosTemporadas.class);
            temporadas.add(dadosTemporadas);

        }
        temporadas.forEach(System.out::println);

        List<DadosEpisodios> dadosEpisodios = temporadas.stream()
                .flatMap(t -> t.episodios().stream())
                .collect(Collectors.toList());
        List<Episodio> episodios = temporadas.stream()
                .flatMap(t -> t.episodios().stream()
                        .map(d -> new Episodio(t.numero(), d)))
                .collect(Collectors.toList());

        episodios.forEach(System.out::println);

    }

    private void buscarSerie() {
        System.out.println("Digite o nome da série para busca :\n");

        var nomeSerie = leitor.nextLine();
        var json = consumoApi.obterDados(ENDERECO + nomeSerie.replace(" ", "+") + API_KEY);
        DadosGerais dados = conversor.obterDados(json, DadosGerais.class);
        Serie serie = new Serie(dados);
        System.out.println(serie);
        repositorio.save(serie);


    }
    private void dadosGerais() {
        System.out.println("Digite o nome da série para busca :\n");

        var nomeSerie = leitor.nextLine();
        var json = consumoApi.obterDados(ENDERECO + nomeSerie.replace(" ", "+") + API_KEY);
        DadosGerais info = conversor.obterDados(json, DadosGerais.class);
        List<DadosGerais> dadosGerais = new ArrayList<>();
        dadosGerais.add(info);
        List<Serie> series = new ArrayList<>();
        series = dadosGerais.stream()
                .map(d -> new Serie(d))
                .collect(Collectors.toList());

        series.stream()
                .sorted(Comparator.comparing(Serie::getGenero))
                .forEach(System.out::println);


    }


}




