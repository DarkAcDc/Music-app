import java.util.ArrayList;

public class Playlist {
    private String nome;
    private ArrayList<Musica> musicas;

    public Playlist(String nome) {
        this.nome = nome;
        this.musicas = new ArrayList<>();
    }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public void adicionarMusica(Musica musica) {
        musicas.add(musica);
        System.out.println("Musica adicionada a playlist: " + musica.getTitulo());
    }
    public void removerMusica(int indice) {
        if (indice >= 0 && indice < musicas.size()) {
            Musica musicaRemovida = musicas.remove(indice);
            System.out.println("Musica removida da playlist: " + musicaRemovida.getTitulo());
        } else {
            System.out.println("ID invalido.");
        }
    }
    public void listarMusicas() {
        if (musicas.isEmpty()) {
            System.out.println("Playlist vazia.");
        } else {
            System.out.println("\n=== Playlist: " + nome + " ===");
            for (int i = 0; i < musicas.size(); i++) {
                System.out.println("ID:" + (i + 1) + ". " + musicas.get(i).getTitulo());
            }
            System.out.println("Total de musicas: " + musicas.size());
        }
    }

    public void play() {
        player.play();
    }

    public void pause() {
        player.pause();
    }

    public void avancar() {
        player.avancar();
    }

    public void voltar() {
        player.voltar();
    }


    public class Player {
        private ArrayList<Musica> fila;
        private int indiceAtual;

        public Player(ArrayList<Musica> fila) {
            this.fila = fila;
            this.indiceAtual = 0;
        }

        public void play() {
            if (!fila.isEmpty()) {
                fila.get(indiceAtual).play();
            } else {
                System.out.println("Playlist vazia.");
            }
        }
    }
    public void pause() {
        System.out.println("Pausando playlist...");
    }
    public void resume() {
        System.out.println("Resuming playlist...");
    }
    */
    public int getDuracaoTotal() {
        int duracaoTotal = 0;
        for (Musica musica : musicas) {
            duracaoTotal += musica.getDuracao();
        }
        return duracaoTotal;
    }
    public int getNumeroMusicas() {
        return musicas.size();
    }
}
