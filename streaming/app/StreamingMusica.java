package streaming.app;

import java.util.HashMap;
import java.util.Scanner;

import streaming.modelo.*;

public class StreamingMusica {
 
 
    // ArrayLists para armazenar os dados das músicas
    // static ArrayList<String> titulos = new ArrayList<>();
    // static ArrayList<String> artistas = new ArrayList<>();
    // static ArrayList<Integer> duracoes = new ArrayList<>();
    // static ArrayList<String> generos = new ArrayList<>();

    static Usuario user = new Usuario("User");

    static Playlist globalPlaylist = user.getPlaylist(0);
 
 
    static Scanner scanner = new Scanner(System.in);
 
 
    public static void main(String[] args) {
        // Adicionar músicas de teste
        adicionarMusicasTeste();
 
 
        int opcao;
        do {
            exibirMenu();
            opcao = lerOpcao();
            processarOpcao(opcao);
        } while (opcao != 0);
 
 
        System.out.println("\n🎵 Até logo! 🎵");
        scanner.close();
    }
 
 
    /**
     * LIVE CODING: Professor implementa este método
     * Exibe o menu principal do sistema
     */
    static void exibirMenu() {
        System.out.println("\n=== SISTEMA DE STREAMING ===");
        System.out.println("1. Cadastrar música");
        System.out.println("2. Listar músicas");
        System.out.println("3. Buscar música");
        System.out.println("4. Criar playlist");
        System.out.println("5. Gerenciar playlists");
        System.out.println("6. Exibir estatísticas");
        System.out.println("0. Sair");
        System.out.print("Escolha: ");
    }

    static void exibirMenuPlaylist() {
        System.out.println("\n=== GERENCIAR PLAYLISTS ===");
        System.out.println("1. Listar minhas playlists");
        System.out.println("2. Adicionar música a uma playlist");
        System.out.println("3. Remover música a uma playlist");
        System.out.println("4. Exibir detalhes de uma playlist");
        System.out.println("0. Voltar");
        System.out.print("Escolha: ");
    }
 
 
    /**
     * FORNECIDO: Lê opção com tratamento de erro
     */
    public static int lerOpcao() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
 
 
    /**
     * LIVE CODING: Professor implementa este método
     * Processa a opção escolhida
     */
    public static void processarOpcao(int opcao) {
 
 
        switch (opcao) {
            case 1:
                cadastrarMusica();
                break;
            case 2:
                listarMusicas();
                break;
            case 3:
                buscarMusicaPlaylist(globalPlaylist);
                break;
            case 4:
                criarPlaylist();
                break;
            case 5:
                break;
            case 6:
                estatisticas();
                break;
            case 0:
                break;
            default:
                System.out.println("Opção não implementada");
                break;
        }
    }
 
 
    /**
     * LIVE CODING: Professor implementa este método (PRINCIPAL)
     * Cadastra uma nova música
     */
    public static void cadastrarMusica() {
        System.out.println("\n--- CADASTRAR MÚSICA ---");
 
 
        // 1. Solicitar título
        // 2. Validar título (não vazio)
        // 3. Solicitar artista
        // 4. Validar artista
        // 5. Solicitar duração
        // 6. Validar duração
        // 7. Adicionar nos ArrayLists
        // 8. Exibir mensagem de sucesso
 
 
        System.out.println("Digite o Titulo da Música:");
 
 
        var titulo = scanner.nextLine();
 
 
        if (titulo.isBlank()) {
            System.out.println("Titulo esta em branco\nAbortando...");
            return;
        }
 
 
        System.out.println("Digite o nome do Artista da Música:");
 
 
        var artista = scanner.nextLine();
 
 
        if (artista.isBlank()) {
            System.out.println("Artista esta branco\nAbortando...");
            return;
        }
 
 
        System.out.println("Digite o Genero da Música:");
 
 
        var genero = scanner.nextLine();
 
 
        if (genero.isBlank()) {
            System.out.println("Gênero esta branco\nAbortando...");
            return;
        }
 
 
        System.out.println("Digite a Duração da Música (em segundos):");
 
 
        var duracao = scanner.nextInt();
 
 
        if (duracao < 0) {
            System.out.println("Duração não pode estar em valor negativo\nAbortando...");
            return;
        }

        /*
        titulos.add(titulo);
        artistas.add(artista);
        generos.add(genero);
        duracoes.add(duracao);
        */

        var mus = new Musica(titulo, artista, duracao, genero);
        globalPlaylist.adicionarMusica(mus);
 
 
 
 
        System.out.println("Música Cadastrada!");
    }
 
 
    /**
     * LIVE CODING: Professor implementa este método
     * Lista todas as músicas
     */
    public static void listarMusicas() {
        System.out.println("\n--- MÚSICAS CADASTRADAS ---");
 
 
        // 1. Verificar se está vazio
        // 2. Percorrer ArrayLists
        // 3. Exibir cada música formatada
 
 
        if (globalPlaylist.getQuantidadeMusicas() == 0) {
            System.out.println("Lista de titulos esta vazia");
            return;
        }


        globalPlaylist.listarMusicas();
 
    }

    static void buscarMusicaPlaylist(Playlist playlist) {
        System.out.println("Pesquise músicas por meio de titulo, artista e genero (pode deixar vazio alguns campos): ");

        System.out.println("Titulo:");
        var titulo = scanner.nextLine();

        System.out.println("Artista:");
        var artista = scanner.nextLine();

        System.out.println("Genero:");
        var genero = scanner.nextLine();

        var selecao = playlist.encontrarMusicas(titulo, artista, genero);

        if (selecao.isEmpty()) {
            System.out.println("Musica não encontrada!");
            return;
        }

        System.out.println("Musicas Encontradas:");
        selecao.forEach((ind, musica) -> {
            var fmt = String.format("Indice: %d / %s - %s / Genero: %s / Duracao: %s", 
                ind,
                musica.getArtista(),
                musica.getTitulo(),
                musica.getGenero(),
                formatarDuracao(musica.getDuracaoSegundos())
            );

            System.out.println(fmt);
        });
    }

    static void criarPlaylist() {
        System.out.println("Digite o nome da Playlist: ");
        var response = scanner.nextLine();
        response.trim();

        user.criarPlaylist(response);
        System.out.println("Playlist Criada!");
    }

    // TODO: Consertar as estatisticas ainda
    static void estatisticas() {
        System.out.println("=== ESTATÍSTICAS DO SISTEMA ===");
        System.out.println("Total de músicas: " + globalPlaylist.getQuantidadeMusicas());

        System.out.println("Duração Total: " + formatarDuracao(globalPlaylist.getDuracaoTotal()));
 
        int duracaoMedia = globalPlaylist.getDuracaoTotal() / globalPlaylist.getQuantidadeMusicas();
 
        System.out.println("Duração média: " + formatarDuracao(duracaoMedia));

        var counterGen = new HashMap<String, Integer>();
        for (Musica musica : globalPlaylist.getMusicas()) {
            if (counterGen.get(musica.getGenero()) != null) {
                counterGen.replace(musica.getGenero(), counterGen.get(musica.getGenero()) + 1);
            }
            else {
                counterGen.put(musica.getGenero(), 1);
            }
        }
    }
 
 
    /**
     * FORNECIDO: Formata duração
     */
    public static String formatarDuracao(int segundos) {
        int min = segundos / 60;
        int seg = segundos % 60;
        return String.format("%d:%02d", min, seg);
    }
 
 
    /**
     * FORNECIDO: Músicas de teste
     */
    public static void adicionarMusicasTeste() {
        /*
        titulos.add("Bohemian Rhapsody");
        artistas.add("Queen");
        duracoes.add(354);
        generos.add("Rock");
 
 
        titulos.add("Billie Jean");
        artistas.add("Michael Jackson");
        duracoes.add(293);
        generos.add("Pop");
        */

        user.criarPlaylist("Rock");
        var rock = user.getPlaylist(1);
        var BR = new Musica("Bohemian Rhapsody", "Queen", 354, "Rock");
        globalPlaylist.adicionarMusica(BR);
        rock.adicionarMusica(BR);

        user.criarPlaylist("Pop");
        var pop = user.getPlaylist(2);
        var BJ = new Musica("Billie Jean", "Michael Jackson", 293, "Pop");
        globalPlaylist.adicionarMusica(BJ);
        pop.adicionarMusica(BJ);
    }
}