public class Musica {
    private String titulo;
    private String artista;
    private int duracao; // em segundos
    private String genero;

    public Musica(String titulo, String artista, int duracao, String genero) {
        if (titulo == null || titulo.isBlank()) {
            throw new IllegalArgumentException("Título não pode ser vazio.");
        }
        if (artista == null || artista.isBlank()) {
            throw new IllegalArgumentException("Artista não pode ser vazio.");
        }
        if (duracao <= 0 || duracao > 720) {
            throw new IllegalArgumentException("Duração invalida a musica deve ter entre 1 e 720 segundos.");
        }
        if (!generoValido(genero)) {
            throw new IllegalArgumentException("Gênero inválido. Use Pop, Rock, Jazz, Eletrônica, Hip-Hop, clássica, Funk, Indie, Pagode, MPB ou NuMetal.");
        }

        this.titulo = titulo;
        this.artista = artista;
        this.duracao = duracao;
        this.genero = genero;
    }

    private boolean generoValido(String genero) {
        String[] generosValidos = {"Pop", "Rock", "Jazz", "Eletrônica", "Hip-Hop", "Clássica", "Funk", "Indie", "Pagode", "MPB", "NuMetal"};
        for (String g : generosValidos) {
            if (g.equalsIgnoreCase(genero)) {
                return true;
            }
        }
        return false;
    }

    public String getTitulo() { return titulo; }
    public String getArtista() { return artista; }
    public int getDuracao() { return duracao; }
    public String getGenero() { return genero; }


    public String formatarDuracao() {
        int min = duracao / 60;
        int seg = duracao % 60;
        return String.format("%d:%02d", min, seg);
    }

    @Override
    public String toString() {
        return String.format("Título: %s | Artista: %s | Duração: %s | Gênero: %s",
                titulo, artista, formatarDuracao(), genero);
    }
}
