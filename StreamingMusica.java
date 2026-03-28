import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;
 
class Musica {
    String titulo;
    String artista;
    int duracaoSegundos;
    String genero;

    public Musica(String titulo, String artista, int duracaoSegundos, String genero) {
        this.titulo = titulo;
        this.artista = artista;
        this.duracaoSegundos = duracaoSegundos;
        this.genero = genero;
    }

    void exibir() {
        final String format = "%s - %s // Genero: %s // Duração: %s";

        var message = String.format(format, this.artista, this.titulo, this.genero, this.getDuracaoFormatada());

        System.out.println(message);
    }

    String getDuracaoFormatada() {
        int min = this.duracaoSegundos / 60;
        int seg = this.duracaoSegundos % 60;
        return String.format("%d:%d", min, seg);
    }

    boolean contemTitulo(String busca) {
        return this.titulo.contains(busca);
    }

    boolean contemArtista(String busca) {
        return this.artista.contains(busca);
    }
}

class Playlist {
    String nome;
    ArrayList<Musica> musicas;

    public Playlist(String nome) {
        this.nome = nome;
        this.musicas = new ArrayList<Musica>();
    }

    void adicionarMusica(Musica musica) {
        this.musicas.add(musica);
    }

    void removerMusica(int indice) {
        Musica mus = this.musicas.get(indice);

        if (mus != null) {
            this.musicas.remove(indice);
        }
    }

    void listarMusicas() {
        for (Musica musica : this.musicas) {
            musica.exibir();
        }
    }

    int getDuracaoTotal() {
        int result = 0;

        for (Musica musica : this.musicas) {
            result += musica.duracaoSegundos;
        }

        return result;
    }

    int getQuantidadeMusicas() {
        return this.musicas.size();
    }
}

class Usuario {
    String nome;
    ArrayList<Playlist> playlists;

    public Usuario(String nome) {
        this.nome = nome;
        this.playlists = new ArrayList<Playlist>();

        this.playlists.add(new Playlist("Global"));
    }

    void criarPlaylist(String nome) {
        var ply = new Playlist(nome);

        this.playlists.add(ply);
    }

    Playlist getPlaylist(int indice) {
        try
        {
            return this.playlists.get(indice);
        }
        catch (IndexOutOfBoundsException e)
        {
            return new Playlist("__ERRO");
        }
    }

    Playlist getPlaylist(String nome) {
        var ply = new Playlist("__ERRO");

        for (Playlist playlist : playlists) {
            if (playlist.nome.equals(nome)) {
                ply = playlist;
                break;
            }
        }

        return ply;
    }

    void listarPlaylists() {
        final String format = "Nome: %s, Total de Músicas: %d";

        System.out.println("PLAYLISTS:");
        for (Playlist playlist : playlists) {
            var msg = String.format(format, playlist.nome, playlist.getQuantidadeMusicas());
            System.out.println(msg);
        }
    }
}


public class StreamingMusica {
 
 
    // ArrayLists para armazenar os dados das músicas
    static ArrayList<String> titulos = new ArrayList<>();
    static ArrayList<String> artistas = new ArrayList<>();
    static ArrayList<Integer> duracoes = new ArrayList<>();
    static ArrayList<String> generos = new ArrayList<>();

    static Usuario user = new Usuario("User");

    static Playlist globalPlaylist = user.getPlaylist("Global");
 
 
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
    public static void exibirMenu() {
        System.out.println("\n=== SISTEMA DE STREAMING ===");
        System.out.println("1. Cadastrar música");
        System.out.println("2. Listar músicas");
        System.out.println("3. Buscar por título");
        System.out.println("4. Buscar por artista");
        System.out.println("5. Buscar por gênero");
        System.out.println("0. Sair");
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
                buscarGeral(titulos, "titulo");
                break;
            case 4:
                buscarGeral(artistas, "artista");
                break;
            case 5:
                System.out.println("Generos Disponiveis:");
                var gens = new ArrayList<String>();
                for (String nome : generos) {
                    if (gens.contains(nome)) {
                        break;
                    }
                    System.out.println(nome);
                    gens.add(nome);
                }
                buscarGeral(generos, "genero");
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
 
 
        var titulo = scanner.next();
 
 
        if (titulo.isBlank()) {
            System.out.println("Titulo esta em branco\nAbortando...");
            return;
        }
 
 
        System.out.println("Digite o nome do Artista da Música:");
 
 
        var artista = scanner.next();
 
 
        if (artista.isBlank()) {
            System.out.println("Artista esta branco\nAbortando...");
            return;
        }
 
 
        System.out.println("Digite o Genero da Música:");
 
 
        var genero = scanner.next();
 
 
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

        /*
        final String format = "%s - %s // Genero: %s // Duração: %s";
        for (int iterator = 0; iterator <= titulos.size() - 1; iterator++) {
            var artista = titulos.get(iterator);
            var titulo = titulos.get(iterator);
            var genero = generos.get(iterator);
            var duracao = duracoes.get(iterator);
 
 
            String duracao_msg = formatarDuracao(duracao);
 
 
            var msg = String.format(format, artista, titulo, genero, duracao_msg);
            System.out.println(msg);
        }
        */

        globalPlaylist.listarMusicas();
 
    }

    // TODO: Integrar PlaylistGlobal na pesquisa
    public static void buscarGeral(ArrayList<String> lista, String nome) {
        System.out.print("Digite o " + nome + ":\n");
        String busca = scanner.nextLine().toLowerCase();
 
 
        int[] index = {-1};
 
 
        // Dica: usar .contains() e .toLowerCase()
 
 
        for (int i = 0; i < lista.size(); i++) {
            if (lista.get(i).toLowerCase().equals(busca)) {
                index[index.length - 1] = i;
            }
        }
 
 
        if (index[0] == -1) {
            System.out.println("Nenhuma música foi encontrada");
            return;
        }
 
 
        System.out.println("Titulos encontrados! Nestas posições da lista: ");
 
 
        String format = "%d : %s - %s // Genero: %s // Duração: %s";
 
 
        for (int i = 0; i < index.length; i++) {
            var il = index[i];
            var msg = String.format(format, il, artistas.get(il), titulos.get(il), generos.get(il), formatarDuracao(duracoes.get(il)));
            System.out.println(msg);
        }
 
 
    }

    // TODO: Consertar isso ainda
    public static void estatisticas() {
        System.out.println("=== ESTATÍSTICAS DO SISTEMA ===");
        System.out.println("Total de músicas: " + titulos.size());
 
 
        int duracaoTotal = 0;
 
 
        for (int duracao : duracoes) {
            duracaoTotal += duracao;
        }
 
 
        System.out.println("Duração total: " + duracaoTotal);
 
 
        int duracaoMedia = duracaoTotal / duracoes.size();
 
 
        System.out.println("Duração média: " + duracaoMedia);
 
 
        var lista_gens = new HashMap<String, Integer>();
 
 
        for (String gen : generos) {
            if (lista_gens.containsKey(gen)) {
                var valor = lista_gens.get(gen);
                lista_gens.replace(gen, valor + 1);
                continue;
            }
            lista_gens.put(gen, 1);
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
        var rock = user.getPlaylist("Rock");
        var BR = new Musica("Bohemian Rhapsody", "Queen", 354, "Rock");
        globalPlaylist.adicionarMusica(BR);
        rock.adicionarMusica(BR);

        user.criarPlaylist("Pop");
        var pop = user.getPlaylist("Pop");
        var BJ = new Musica("Billie Jean", "Michael Jackson", 293, "Pop");
        globalPlaylist.adicionarMusica(BJ);
        pop.adicionarMusica(BJ);
    }
}