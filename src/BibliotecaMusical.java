import java.util.ArrayList;

public class BibliotecaMusical {
    private ArrayList<Musica> musicas = new ArrayList<>();

    public void adicionarMusica(Musica musica) {
        musicas.add(musica);
    }

    public void listarMusicas() {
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

    public Musica getMusica(int indice) {
        if (indice >= 0 && indice < musicas.size()) {
            return musicas.get(indice);
        }
        return null;
    }
}