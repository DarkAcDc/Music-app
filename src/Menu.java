import java.util.Scanner;

public class Menu {
    private Scanner scanner;
    private BibliotecaMusical biblioteca;
    private Usuario usuario;

    public Menu(Scanner scanner, BibliotecaMusical biblioteca, Usuario usuario) {
        this.scanner = scanner;
        this.biblioteca = biblioteca;
        this.usuario = usuario;
    }

    public void exibirMenuPrincipal() {
        int opcao;
        do {
            System.out.println("\n=== MENU PRINCIPAL ===");
            System.out.println("1. Gerenciar músicas");
            System.out.println("2. Gerenciar playlists");
            System.out.println("3. Gerenciar usuário");
            System.out.println("4. Buscar Musicas");
            System.out.println("0. Sair");
            System.out.print("Escolha: ");
            opcao = lerOpcao();

            switch (opcao) {
                case 1 -> menuMusicas();
                case 2 -> menuPlaylists();
                case 3 -> menuUsuario();
                case 4 -> menuBusca();
                case 0 -> System.out.println("Saindo...");
                default -> System.out.println("Opção inválida!");
            }
        } while (opcao != 0);
    }

    private int lerOpcao() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private void menuBusca() {
        int opcao;
        do {
            System.out.println("\n--- MENU DE BUSCA ---");
            System.out.println("1. Buscar por título");
            System.out.println("2. Buscar por artista");
            System.out.println("3. Buscar por gênero");
            System.out.println("0. Voltar");
            System.out.print("Escolha: ");
            opcao = lerOpcao();

            switch (opcao) {
                case 1 -> {
                    System.out.print("Digite o título: ");
                    biblioteca.buscarPorTitulo(scanner.nextLine());
                }
                case 2 -> {
                    System.out.print("Digite o artista: ");
                    biblioteca.buscarPorArtista(scanner.nextLine());
                }
                case 3 -> {
                    System.out.print("Digite o gênero: ");
                    biblioteca.buscarPorGenero(scanner.nextLine());
                }
                case 0 -> System.out.println("Voltando ao menu principal...");
                default -> System.out.println("Opção inválida!");
            }
        } while (opcao != 0);
    }


    private void menuMusicas() {
        System.out.println("\n--- MENU DE MÚSICAS ---");
        System.out.println("1. Cadastrar música");
        System.out.println("2. Listar músicas");
        System.out.println("3. Buscar músicas");
        System.out.println("4. Exibir estatísticas");
        System.out.println("0. Voltar");

        int opcao = lerOpcao(); // Ler a entrada do usuário
        switch (opcao) {
            case 1 -> cadastrarMusica();
            case 2 -> {
                if (biblioteca != null) {
                    biblioteca.listarMusicas();
                } else {
                    System.out.println("⚠️ Nenhuma biblioteca de músicas disponível!");
                }
            }
            case 3 -> menuBusca();
            case 4 -> {
                if (biblioteca != null) {
                    biblioteca.exibirEstatisticas();
                } else {
                    System.out.println("⚠️ Nenhuma biblioteca de músicas disponível!");
                }
            }
            case 0 -> System.out.println("Voltando ao menu principal...");
            default -> System.out.println("Opção inválida! Insira um número válido.");
        }
    }

    private void cadastrarMusica() {
   if (biblioteca == null) {
       System.out.println("⚠️ Biblioteca não foi inicializada.");
       return;
   }
        System.out.println("\n--- CADASTRAR MÚSICA ---");

        String titulo;
        do {
            System.out.print("Título: ");
            titulo = scanner.nextLine();
            if (titulo.isBlank()) {
                System.out.println("Título não pode estar vazio.");
            }
        } while (titulo.isBlank());

        String artista;
        do {
            System.out.print("Artista: ");
            artista = scanner.nextLine();
            if (artista.isBlank()) {
                System.out.println("Artista não pode estar vazio.");
            }
        } while (artista.isBlank());

        int duracao = 0;
        while (true) {
            System.out.print("Duração (segundos): ");
            try {
                duracao = Integer.parseInt(scanner.nextLine());
                if (duracao > 0 && duracao <= 720) {
                    break;
                } else {
                    System.out.println("Duração deve estar entre 1 e 720 segundos.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Duração inválida! Digite apenas números.");
            }
        }

        String genero;
        while (true) {
            System.out.print("Gênero: ");
            genero = scanner.nextLine();
            try {
                Musica teste = new Musica(titulo, artista, duracao, genero);
                biblioteca.adicionarMusica(teste);
                System.out.println("Música cadastrada com sucesso!");
                break;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private void menuPlaylists() {
   if (usuario == null) {
       System.out.println("⚠️ Nenhum usuário definido.");
       return;
   }
   
   if (biblioteca == null) {
       System.out.println("⚠️ Biblioteca não foi inicializada.");
       return;
   }
        int opcao;
        do {
            System.out.println("\n--- MENU DE PLAYLISTS ---");
            System.out.println("1. Criar playlist");
            System.out.println("2. Listar playlists");
            System.out.println("3. Acessar playlist");
            System.out.println("4. Playlists automáticas");
            System.out.println("0. Voltar");
            opcao = lerOpcao();

            switch (opcao) {
                case 1 -> {
                    System.out.print("Nome da playlist: ");
                    String nomePlaylist = scanner.nextLine();
                    usuario.adicionarPlaylist(nomePlaylist);
                }
                case 2 -> usuario.listarPlaylists();
                case 3 -> {
                    usuario.listarPlaylists();
                    System.out.print("Digite o ID da playlist: ");
                    int indice = lerOpcao() - 1;
                    Playlist playlist = usuario.acessarPlaylist(indice);
                    if (playlist != null) {
                        menuDentroDaPlaylist(playlist);
                    }
                }
                case 4 -> menuPlaylistsAutomaticas();
                case 0 -> System.out.println("Voltando ao menu principal...");
                default -> System.out.println("Opção inválida!");
            }
        } while (opcao != 0);
    }

    private void menuPlaylistsAutomaticas(){
                    if (usuario.getPlaylistsAutomaticas().isEmpty()) {
                        System.out.println("⚠️ Nenhuma playlist automática disponível.");
                    }
                }

    private void menuDentroDaPlaylist(Playlist playlist) {
        int opcao;
        do {
            System.out.println("\n--- PLAYLIST: " + playlist.getNome() + " ---");
            System.out.println("1. Adicionar música da biblioteca");
            System.out.println("2. Remover música");
            System.out.println("3. Listar músicas");
            System.out.println("4. Mostrar estatísticas da playlist");
            System.out.println("5. Play ▶");
            System.out.println("6. Pause ⏸");
            System.out.println("7. Avançar ⏭");
            System.out.println("8. Voltar ⏮");
            System.out.println("0. Retornar ao menu de playlists");
            System.out.print("Escolha: ");
            opcao = lerOpcao();

            switch (opcao) {
                case 1 -> {
                    biblioteca.listarMusicas();
                    System.out.print("Digite o índice da música para adicionar: ");
                    int indice = lerOpcao() - 1;
                    Musica musica = biblioteca.getMusica(indice);
                    if (musica != null) {
                        playlist.adicionarMusica(musica);
                    }
                }
                case 2 -> {
                    playlist.listarMusicas();
                    System.out.print("Digite o índice da música para remover: ");
                    int indice = lerOpcao() - 1;
                    playlist.removerMusica(indice);
                }
                case 3 -> playlist.listarMusicas();
                case 4 -> {
                    System.out.println("Quantidade de músicas: " + playlist.getNumeroMusicas());
                    System.out.println("Duração total: " + playlist.getDuracaoTotal() + " segundos");
                }
                case 5 -> playlist.play();
                case 6 -> playlist.pause();
                case 7 -> playlist.avancar();
                case 8 -> playlist.voltar();
                case 0 -> System.out.println("Voltando ao menu de playlists...");
                default -> System.out.println("Opção inválida!");
            }
        } while (opcao != 0);
    }

    private void menuUsuario() {
        int opcao;
        do {
            System.out.println("\n--- MENU USUÁRIO ---");
            System.out.println("1. Criar usuário Free");
            System.out.println("2. Criar usuário Premium");
            System.out.println("3. Listar playlists do usuário");
            System.out.println("4. Abrir menu do usuário atual");
            System.out.println("0. Voltar");
            System.out.print("Escolha: ");
            opcao = lerOpcao();

            switch (opcao) {
                case 1 -> {
                    System.out.print("Digite o nome do usuário: ");
                    String nome = scanner.nextLine();
                    usuario = new UsuarioFree(nome);
                    System.out.println("Usuário Free criado com sucesso!");
                }
                case 2 -> {
                    System.out.print("Digite o nome do usuário: ");
                    String nome = scanner.nextLine();
                    System.out.print("Tipo de assinatura (Mensal/Anual): ");
                    String tipo = scanner.nextLine();
                    usuario = new UsuarioPremium(nome, tipo);
                    System.out.println("Usuário Premium criado com sucesso!");
                }
                case 3 -> usuario.listarPlaylists();
                case 4 -> {
                    if (usuario instanceof UsuarioFree free) {
                        free.menuFree(biblioteca);
                    } else if (usuario instanceof UsuarioPremium premium) {
                        premium.menuPremium(biblioteca);
                    } else {
                        System.out.println("Nenhum usuário definido.");
                    }
                }
                case 0 -> System.out.println("Voltando ao menu principal...");
                default -> System.out.println("Opção inválida!");
            }
        } while (opcao != 0);
    }
}