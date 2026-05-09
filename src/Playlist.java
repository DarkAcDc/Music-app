import java.util.ArrayList;

public class Playlist {
    private String nome;
    private ArrayList<Musica> musicas;
    private Player player;

    public Playlist(String nome) {
        this.nome = nome;
        this.musicas = new ArrayList<>();
        this.player = new Player(musicas);
    }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public void adicionarMusica(Musica musica) {
        musicas.add(musica);
        System.out.println("🎵 Música adicionada à playlist: " + musica.getTitulo());
    }

    public void removerMusica(int indice) {
        if (indice >= 0 && indice < musicas.size()) {
            Musica removida = musicas.remove(indice);
            System.out.println("🗑️ Música removida: " + removida.getTitulo());
        } else {
            System.out.println("❌ Índice inválido.");
        }
    }

    public void listarMusicas() {
        if (musicas.isEmpty()) {
            System.out.println("⚠️ Playlist vazia.");
        } else {
            System.out.println("\n=== Playlist: " + nome + " ===");
            for (int i = 0; i < musicas.size(); i++) {
                System.out.println((i + 1) + ". " + musicas.get(i));
            }
            System.out.println("Total de músicas: " + musicas.size());
        }
    }

    public void play() { player.play(); }
    public void pause() { player.pause(); }
    public void avancar() { player.avancar(); }
    public void voltar() { player.voltar(); }

    public int getDuracaoTotal() {
        return musicas.stream().mapToInt(Musica::getDuracao).sum();
    }

    public int getNumeroMusicas() {
        return musicas.size();
    }

    public void menuPlaylistsAutomaticas(BibliotecaMusical biblioteca, Usuario usuario) {
        int opcao;
        do {
            System.out.println("\n=== PLAYLISTS AUTOMÁTICAS ===");
            System.out.println("1. Top 10 Mais Tocadas");
            System.out.println("2. Recomendadas para Você");
            System.out.println("3. Adicionadas Recentemente");
            System.out.println("0. Voltar");
            System.out.print("Escolha: ");
            opcao = lerOpcao();

            switch (opcao) {
                case 1 -> {
                    Playlist top10 = biblioteca.gerarTop10MaisTocadas();
                    usuario.adicionarPlaylist(top10.getNome());
                }
                case 2 -> {
                    Playlist recomendadas = biblioteca.gerarRecomendadas(usuario);
                    usuario.adicionarPlaylist(recomendadas.getNome());
                }
                case 3 -> {
                    Playlist recentes = biblioteca.gerarAdicionadasRecentemente();
                    usuario.adicionarPlaylist(recentes.getNome());
                }
                case 0 -> System.out.println("Voltando...");
                default -> System.out.println("Opção inválida!");
            }
        } while (opcao != 0);
    }

    private int lerOpcao() {
        try {
            return new java.util.Scanner(System.in).nextInt();
        } catch (NumberFormatException e) {
            System.out.println("⚠️ Opção inválida!");
            return -1;
        }
    }

    public static class Player {
        private ArrayList<Musica> fila;
        private int indiceAtual;

        public Player(ArrayList<Musica> fila) {
            this.fila = fila;
            this.indiceAtual = 0;
        }

        public void play() {
            if (!fila.isEmpty() && indiceValido()) {
                fila.get(indiceAtual).play();
            } else {
                System.out.println("⚠️ Playlist vazia.");
            }
        }

        public void pause() {
            if (!fila.isEmpty() && indiceValido()) {
                fila.get(indiceAtual).pause();
            } else {
                System.out.println("⚠️ Nenhuma música tocando.");
            }
        }

        public void avancar() {
            if (indiceAtual < fila.size() - 1) {
                indiceAtual++;
                play();
            } else {
                System.out.println("⚠️ Você já está na última música.");
            }
        }

        public void voltar() {
            if (indiceAtual > 0) {
                indiceAtual--;
                play();
            } else {
                System.out.println("⚠️ Você já está na primeira música.");
            }
        }

        private boolean indiceValido() {
            return indiceAtual >= 0 && indiceAtual < fila.size();
        }
    }
}