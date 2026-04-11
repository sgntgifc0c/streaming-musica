package streaming.modelo;

import java.util.ArrayList;
import java.util.HashMap;

public class Playlist {
    private String nome;
    private ArrayList<Musica> musicas;

    public Playlist(String nome) {
        this.nome = nome;
        this.musicas = new ArrayList<Musica>();
    }

    public void adicionarMusica(Musica musica) {
        if (musica == null) {
            return;
        }

        this.musicas.add(musica);
    }

    public void removerMusica(int indice) {
        Musica mus = this.musicas.get(indice);

        if (mus != null) {
            this.musicas.remove(indice);
        }
    }

    public void listarMusicas() {
        for (Musica musica : this.musicas) {
            musica.exibir();
        }
    }

    public HashMap<Integer, Musica> encontrarMusicas(String titulo, String artista, String genero) {
        int ind = 0;
        var selecao = new HashMap<Integer, Musica>();

        for (Musica musica : musicas) {
            if (!titulo.isBlank() && musica.contemTitulo(titulo)) {
                selecao.put(ind, musica);
            }

            if (!artista.isBlank() && musica.contemArtista(artista)) {
                if (selecao.get(ind) == null) {
                    selecao.put(ind, musica);
                }
            }
            
            if (!genero.isBlank() && genero.equals(musica.getGenero())) {
                if (selecao.get(ind) == null) {
                    selecao.put(ind, musica);
                }
            }

            ind++;
        }

        return selecao;
    }

    public int getDuracaoTotal() {
        int result = 0;

        for (Musica musica : this.musicas) {
            result += musica.getDuracaoSegundos();
        }

        return result;
    }

    public int getQuantidadeMusicas() {
        return this.musicas.size();
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (nome == null || nome.isBlank()) {
            return;
        }

        this.nome = nome;
    }

    public ArrayList<Musica> getMusicas() {
        return musicas;
    }

    public void setMusicas(ArrayList<Musica> musicas) {
        this.musicas = musicas;
    }

    
}
