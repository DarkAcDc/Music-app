import java.util.Scanner;

public class StreamingMusica {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        BibliotecaMusical biblioteca = new BibliotecaMusical();
        biblioteca.adicionarMusicasTeste();

        System.out.print("Digite seu nome: ");
        String nomeUsuario = scanner.nextLine();
        Usuario usuario = new Usuario(nomeUsuario);

        Menu menu = new Menu(scanner, biblioteca, usuario);
        menu.exibirMenuPrincipal();

        System.out.println("\n🎵 Até logo! 🎵");
        scanner.close();
    }
}
/*
    //Parte base que ja funcionava
    public static void main(String[] args) {
        biblioteca.adicionarMusicasTeste();

        int opcao;
        do {
            exibirMenu();
            opcao = lerOpcao();
            processarOpcao(opcao);
        } while (opcao != 0);

        System.out.println("\n🎵 Até logo! 🎵");
        scanner.close();
    }
    //Menu antigo
    public static void exibirMenu() {
        System.out.println("\n=== SISTEMA DE STREAMING ===");
        System.out.println("1. Cadastrar música");
        System.out.println("2. Listar músicas");
        System.out.println("3. Buscar por título");
        System.out.println("4. Buscar por artista");
        System.out.println("5. Buscar por gênero");
        System.out.println("6. Exibir estatisticas");
        System.out.println("0. Sair");
        System.out.print("Escolha: ");
    }

    public static int lerOpcao() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public static void processarOpcao(int opcao) {
        switch (opcao) {
            case 1 -> cadastrarMusica();
            case 2 -> biblioteca.listarMusicas();
            case 3 -> {
                System.out.print("Digite o título: ");
                String busca = scanner.nextLine();
                biblioteca.buscarPorTitulo(busca);
            }
            case 4 -> {
                System.out.print("Digite o artista: ");
                String busca = scanner.nextLine();
                biblioteca.buscarPorArtista(busca);
            }
            case 5 -> {
                System.out.print("Digite o genero: ");
                String busca = scanner.nextLine();
                biblioteca.buscarPorGenero(busca);
            }
            case 6 -> biblioteca.exibirEstatisticas();
            case 0 -> System.out.println("Saindo...");
            default -> System.out.println("Opção inválida!");
        }
    }

    public static void cadastrarMusica() {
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
                    break; // válido, sai do loop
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
}
*/