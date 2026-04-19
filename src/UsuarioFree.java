public class UsuarioFree extends Usuario {
    private int limiteReproducoes = 30;
    private int contadorReproducoes = 0;

    public UsuarioFree(String nome) {
        super(nome);
    }

    @Override
    public void reproduzirMusica(Musica musica) {
        if (contadorReproducoes < limiteReproducoes) {
            contadorReproducoes++;
            historico.add(musica);
            System.out.println("Reproduzindo (qualidade normal): " + musica.getTitulo());
            if (contadorReproducoes % 5 == 0) {
                System.out.println("🎵 Anúncio: Faça upgrade para Premium!");
            }
        } else {
            System.out.println("Limite diário de reproduções atingido!");
        }
    }

    @Override
    public void adicionarPlaylist(String nomePlaylist) {
        if (playlists.size() < 3) {
            super.adicionarPlaylist(nomePlaylist);
        } else {
            System.out.println("Limite de 3 playlists atingido. Faça upgrade para Premium!");
        }
    }

    public void menuFree(BibliotecaMusical biblioteca) {
        int opcao;
        do {
            System.out.println("\n--- MENU FREE ---");
            System.out.println("1. Reproduzir música");
            System.out.println("2. Ver histórico");
            System.out.println("3. Criar playlist (máx. 3)");
            System.out.println("4. Fazer upgrade para Premium");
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
                case 3 -> adicionarPlaylist("Nova Playlist Free");
                case 4 -> System.out.println("Upgrade para Premium disponível!");
                case 0 -> System.out.println("Saindo do menu Free...");
                default -> System.out.println("Opção inválida!");
            }
        } while (opcao != 0);
    }
}