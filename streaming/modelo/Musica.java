package streaming.modelo;

public class Musica {
    private final String[] generosValidos = {
        "Pop",
        "Rock",
        "Jazz",
        "Eletrônica",
        "Hip-Hop",
        "Clássica"  
    };

    private String titulo;
    private String artista;
    private int duracaoSegundos;
    private String genero;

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

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        if (titulo == null || titulo.isBlank()) {
            return;
        }

        titulo.trim();

        this.titulo = titulo;
    }

    public String getArtista() {
        return artista;
    }

    public void setArtista(String artista) {
        if (artista == null || artista.isBlank()) {
            return;
        }

        artista.trim();

        this.artista = artista;
    }

    public int getDuracaoSegundos() {
        return duracaoSegundos;
    }

    public void setDuracaoSegundos(int duracaoSegundos) {
        if (duracaoSegundos <= 0 || duracaoSegundos >= 3600) {
            return;
        }

        this.duracaoSegundos = duracaoSegundos;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        genero.trim();

        for (String string : generosValidos) {
            if (string.equalsIgnoreCase(genero)) {
                this.genero = string;
            }
        }
    }

    
}