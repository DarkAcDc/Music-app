import java.util.ArrayList;
import java.util.List;

public class BibliotecaMusical {
    private static ArrayList<Musica> musicas = new ArrayList<>();

    public void adicionarMusica(Musica musica) {
        musicas.add(musica);
    }

    public static void listarMusicas() {
        if (musicas.isEmpty()) {
            System.out.println("Nenhuma música cadastrada.");
        } else {
            int i = 1;
            for (Musica m : musicas) {
                System.out.println("ID:"+i + ". " + m);
                i++;
            }
            System.out.printf("...%nTotal: %d música(s)%n", musicas.size());
        }
    }

    public void buscarPorTitulo(String titulo) {
        boolean encontrada = false;
        for (Musica m : musicas) {
            if (m.getTitulo().toLowerCase().contains(titulo.toLowerCase())) {
                System.out.println(m);
                encontrada = true;
            }
        }
        if (!encontrada) {
            System.out.println("Nenhuma música encontrada com esse título.");
        }
    }

    public void buscarPorArtista(String artista) {
        boolean encontrada = false;
        for (Musica m : musicas) {
            if (m.getArtista().toLowerCase().contains(artista.toLowerCase())) {
                System.out.println(m);
                encontrada = true;
            }
        }
        if (!encontrada) {
            System.out.println("Nenhuma música encontrada desse artista.");
        }
    }

    public void buscarPorGenero(String genero) {
        boolean encontrada = false;
        for (Musica m : musicas) {
            if (m.getGenero().toLowerCase().contains(genero.toLowerCase())) {
                System.out.println(m);
                encontrada = true;
            }
        }
        if (!encontrada) {
            System.out.println("Nenhuma música encontrada com esse título.");
        }
    }

    public void adicionarMusicasTeste() {
        adicionarMusica(new Musica("Bohemian Rhapsody", "Queen", 354, "Rock"));
        adicionarMusica(new Musica("Billie Jean", "Michael Jackson", 293, "Pop"));
        adicionarMusica(new Musica("In The End", "Linkin Park", 213, "NuMetal"));
    }

    public void exibirEstatisticas() {
        if (musicas.isEmpty()) {
            System.out.println("Nenhuma música cadastrada.");
            return;
        }

        int total = musicas.size();
        int somaDuracao = 0;

        String generoMaisCadastrado = null;
        int maxCount = 0;

        for (Musica m : musicas) {
            String genero = m.getGenero();
            int count = 0;
            for (Musica n : musicas) {
                if (n.getGenero().equalsIgnoreCase(genero)) {
                    count++;
                }
            }
            if (count > maxCount) {
                maxCount = count;
                generoMaisCadastrado = genero;
            }
        }

        System.out.println("\n=== ESTATÍSTICAS ===");
        System.out.println("Total de músicas: " + total);

        for (Musica m : musicas) {
            somaDuracao += m.getDuracao();
        }

        System.out.println("Duração total: " + somaDuracao + " segundos (" + somaDuracao / 60 + " minutos)");

        double mediaDuracao = (double) somaDuracao / total;
        System.out.printf("Duração média: %.2f segundos (%.2f minutos)%n",
                mediaDuracao, mediaDuracao / 60);

        System.out.println("Genero mais cadastrado: " + generoMaisCadastrado);
    }

    public static Musica getMusica(int indice) {
        if (indice >= 0 && indice < musicas.size()) {
            return musicas.get(indice);
        }
        return null;
    }
    public Playlist gerarTop10MaisTocadas() {
        Playlist playlist = new Playlist("Top 10 Mais Tocadas");
        List<Musica> maisTocadas = musicas.stream()
                .sorted((m1, m2) -> Integer.compare(m2.getReproducoes(), m1.getReproducoes()))
                .limit(10)
                .toList();
        for (Musica m : maisTocadas) {
            playlist.adicionarMusica(m);
        }
        return playlist;
    }

    public Playlist gerarRecomendadas(Usuario usuario) {
        Playlist playlist = new Playlist("Recomendadas para " + usuario.nome);
        if (!usuario.historico.isEmpty()) {
            String generoFavorito = usuario.historico.get(usuario.historico.size() - 1).getGenero();
            for (Musica m : musicas) {
                if (m.getGenero().equalsIgnoreCase(generoFavorito)) {
                    playlist.adicionarMusica(m);
                }
            }
        }
        return playlist;
    }

    public Playlist gerarAdicionadasRecentemente() {
        Playlist playlist = new Playlist("Adicionadas Recentemente");
        int inicio = Math.max(0, musicas.size() - 10);
        for (int i = inicio; i < musicas.size(); i++) {
            playlist.adicionarMusica(musicas.get(i));
        }
        return playlist;
    }
}