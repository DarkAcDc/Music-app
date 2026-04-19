import java.util.ArrayList;

public class UsuarioPremium extends Usuario {
    private ArrayList<Musica> musicasBaixadas;
    private String tipoAssinatura; // Mensal ou Anual

    public UsuarioPremium(String nome, String tipoAssinatura) {
        super(nome);
        this.tipoAssinatura = tipoAssinatura;
        this.musicasBaixadas = new ArrayList<>();
    }

    @Override
    public void reproduzirMusica(Musica musica) {
        historico.add(musica);
        System.out.println("Reproduzindo em alta qualidade: " + musica.getTitulo());
    }

    public void baixarMusica(Musica musica) {
        musicasBaixadas.add(musica);
        System.out.println("Música baixada: " + musica.getTitulo());
    }

    public void verMusicasBaixadas() {
        if (musicasBaixadas.isEmpty()) {
            System.out.println("Nenhuma música baixada.");
        } else {
            System.out.println("\n=== Músicas baixadas ===");
            for (Musica m : musicasBaixadas) {
                System.out.println(m);
            }
        }
    }

    public void menuPremium(BibliotecaMusical biblioteca) {
        int opcao;
        do {
            System.out.println("\n--- MENU PREMIUM ---");
            System.out.println("1. Reproduzir música (Alta Qualidade)");
            System.out.println("2. Ver histórico");
            System.out.println("3. Criar playlist (ilimitado)");
            System.out.println("4. Baixar música");
            System.out.println("5. Ver músicas baixadas");
            System.out.println("0. Sair");
            opcao = new java.util.Scanner(System.in).nextInt();

            switch (opcao) {
                case 1 -> {
                    BibliotecaMusical.listarMusicas();
                    System.out.print("Digite o índice da música para reproduzir: ");
                    int indice = new java.util.Scanner(System.in).nextInt() - 1;
                    Musica musica = BibliotecaMusical.getMusica(indice);
                    if (musica != null) {
                        reproduzirMusica(musica);
                    }
                }
                case 2 -> verHistorico();
                case 3 -> adicionarPlaylist("Nova Playlist Premium");
                case 4 -> {
                    BibliotecaMusical.listarMusicas();
                    System.out.print("Digite o índice da música para baixar: ");
                    int indice = new java.util.Scanner(System.in).nextInt() - 1;
                    Musica musica = BibliotecaMusical.getMusica(indice);
                    if (musica != null) {
                        baixarMusica(musica);
                    }
                }
                case 5 -> verMusicasBaixadas();
                case 0 -> System.out.println("Saindo do menu Premium...");
                default -> System.out.println("Opção inválida!");
            }
        } while (opcao != 0);
    }
}
