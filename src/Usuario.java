import java.util.ArrayList;

public class Usuario {
    private String nome;
    private ArrayList<Playlist> playlists;

    public Usuario(String nome) {
        this.nome = nome;
        this.playlists = new ArrayList<>();
    }

    //Usado quando o usuario ja esta definido no main
    //public String getNome() { return nome; }
    //public void setNome(String nome) { this.nome = nome; }

    public void adicionarPlaylist(String nomePlaylist) {
        playlists.add(new Playlist(nomePlaylist));
        System.out.println("Playlist criada: " + nomePlaylist);
    }
    public void listarPlaylists() {
        if (playlists.isEmpty()){
            System.out.println("Nenhuma playlist cadastrada.");
        } else {
            System.out.println("\n=== Playlists de " + nome + " ===");
            for (int i = 0; i < playlists.size(); i++) {
                System.out.println((i + 1) + ". " + playlists.get(i).getNome());
            }
            System.out.printf("...%nTotal: %d playlist(s)%n", playlists.size());
        }
    }
    public Playlist acessarPlaylist(int indice) {
        if (indice >= 0 && indice < playlists.size()) {
            return playlists.get(indice);
        } else {
            System.out.println("Indice invalido.");
            return null;
        }
    }
}
