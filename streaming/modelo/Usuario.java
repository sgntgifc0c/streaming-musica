package streaming.modelo;

import java.util.ArrayList;

public class Usuario {
    private String nome;
    private ArrayList<Playlist> playlists;

    public Usuario(String nome) {
        this.nome = nome;
        this.playlists = new ArrayList<Playlist>();

        this.playlists.add(new Playlist("Global"));
    }

    public void criarPlaylist(String nome) {
        var ply = new Playlist(nome);

        this.playlists.add(ply);
    }

    public Playlist getPlaylist(int indice) {
        try
        {
            return this.playlists.get(indice);
        }
        catch (IndexOutOfBoundsException e)
        {
            return new Playlist("__ERRO");
        }
    }

    /*
    public Playlist getPlaylist(String nome) {
        var ply = new Playlist("__ERRO");

        for (Playlist playlist : playlists) {
            if (playlist.getNome().equals(nome)) {
                ply = playlist;
                break;
            }
        }

        return ply;
    }
    */

    public void listarPlaylists() {
        final String format = "Nome: %s, Total de Músicas: %d";

        System.out.println("PLAYLISTS:");
        for (Playlist playlist : playlists) {
            var msg = String.format(format, playlist.getNome(), playlist.getQuantidadeMusicas());
            System.out.println(msg);
        }
    }
}