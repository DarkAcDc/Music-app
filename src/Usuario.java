import java.util.ArrayList;

public class Usuario {
    protected String nome;
    protected ArrayList<Playlist> playlists;
    protected ArrayList<Musica> historico;

    private static int totalReproducoes = 0;
    public Usuario(String nome) {
        this.nome = nome;
        this.playlists = new ArrayList<>();
        this.historico = new ArrayList<>();
    }

    // Método para adicionar uma playlist
    public void adicionarPlaylist(String nomePlaylist) {
        playlists.add(new Playlist(nomePlaylist));
        System.out.println("🎵 Playlist criada: " + nomePlaylist);
    }

    public void listarPlaylists() {
        if (playlists.isEmpty()) {
            System.out.println("⚠️ Nenhuma playlist cadastrada.");
        } else {
            System.out.println("\n=== Playlists de " + nome + " ===");
            for (int i = 0; i < playlists.size(); i++) {
                System.out.println((i + 1) + ". " + playlists.get(i).getNome());
            }
        }
    }

    public Playlist acessarPlaylist(int indice) {
        if (indice >= 0 && indice < playlists.size()) {
            return playlists.get(indice);
        } else {
            System.out.println("❌ Índice inválido.");
            return null;
        }
    }

    public void verHistorico() {
        if (historico.isEmpty()) {
            System.out.println("⚠️ Nenhuma música reproduzida ainda.");
        } else {
            System.out.println("\n=== Histórico de músicas ===");
            for (Musica m : historico) {
                System.out.println(m);
            }
        }
    }

    public void reproduzirMusica(Musica musica) {
        historico.add(musica);
        totalReproducoes++;
        System.out.println("🎶 Reproduzindo: " + musica.getTitulo());
    }

    public static int getTotalReproducoes() {
        return totalReproducoes;
    }

    public int getNumeroDeReproducoes() {
        return historico.size();
    }

    public CharSequence getPlaylistsAutomaticas() {
        if (playlists.isEmpty()) {
            return "Nenhuma playlist cadastrada.";
        } else {
            return playlists.stream()
                    .map(Playlist::getNome)
                    .reduce((s1, s2) -> s1 + ", " + s2)
                    .orElse("Nenhuma playlist cadastrada.");
        }
    }
}