import java.util.ArrayList;
import java.util.Scanner;

public class StreamingMusica {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        BibliotecaMusical biblioteca = new BibliotecaMusical();
        biblioteca.adicionarMusicasTeste(); // Adiciona músicas de teste

        ArrayList<Usuario> usuarios = new ArrayList<>();
        Usuario usuarioLogado = null;

        int opcao;
        do {
            System.out.println("\n=== SISTEMA DE STREAMING ===");
            System.out.println("1. Criar novo usuário");
            System.out.println("2. Login");
            System.out.println("3. Listar usuários");
            System.out.println("4. Exibir estatísticas do sistema");
            System.out.println("0. Sair");
            System.out.print("Escolha: ");
            opcao = Integer.parseInt(scanner.nextLine());

            switch (opcao) {
                case 1 -> {
                    System.out.print("Digite o nome: ");
                    String nome = scanner.nextLine();
                    System.out.println("Tipo de usuário (1-Free, 2-Premium): ");
                    int tipo = Integer.parseInt(scanner.nextLine());
                    if (tipo == 1) {
                        usuarios.add(new UsuarioFree(nome));
                        System.out.println("Usuário Free criado!");
                    } else if (tipo == 2) {
                        System.out.print("Assinatura (Mensal/Anual): ");
                        String assinatura = scanner.nextLine();
                        usuarios.add(new UsuarioPremium(nome, assinatura));
                        System.out.println("Usuário Premium criado!");
                    } else {
                        System.out.println("⚠️ Tipo inválido. Tente novamente.");
                    }
                }
                case 2 -> {
                    if (usuarios.isEmpty()) {
                        System.out.println("⚠️ Nenhum usuário cadastrado.");
                    } else {
                        System.out.println("\nUsuários cadastrados:");
                        for (int i = 0; i < usuarios.size(); i++) {
                            Usuario u = usuarios.get(i);
                            String tipo = (u instanceof UsuarioPremium) ? "Premium" : "Free";
                            System.out.println((i + 1) + ". " + u.nome + " (" + tipo + ")");
                        }
                        System.out.print("Escolha o usuário: ");
                        int indice = Integer.parseInt(scanner.nextLine()) - 1;
                        if (indice >= 0 && indice < usuarios.size()) {
                            usuarioLogado = usuarios.get(indice);
                            String tipo = (usuarioLogado instanceof UsuarioPremium) ? "Premium" : "Free";
                            System.out.println("✅ Login realizado: " + usuarioLogado.nome + " (" + tipo + ")");
                        } else {
                            System.out.println("⚠️ Usuário inválido.");
                        }
                    }
                }
                case 3 -> {
                    if (usuarios.isEmpty()) {
                        System.out.println("⚠️ Nenhum usuário cadastrado.");
                    } else {
                        System.out.println("\nUsuários cadastrados:");
                        for (int i = 0; i < usuarios.size(); i++) {
                            Usuario u = usuarios.get(i);
                            String tipo = (u instanceof UsuarioPremium) ? "Premium" : "Free";
                            System.out.println((i + 1) + ". " + u.nome + " (" + tipo + ")");
                        }
                    }
                }
                case 4 -> exibirEstatisticasSistema(usuarios);
                case 0 -> System.out.println("Saindo...");
                default -> System.out.println("⚠️ Opção inválida!");
            }
        } while (opcao != 0);

        scanner.close();
    }

    private static void exibirEstatisticasSistema(ArrayList<Usuario> usuarios) {
        int totalUsuarios = usuarios.size();
        int freeUsuarios = 0;
        int premiumUsuarios = 0;
        int totalReproducoes = Usuario.getTotalReproducoes();
        int reproducoesFree = 0;

        for (Usuario u : usuarios) {
            if (u instanceof UsuarioFree) {
                freeUsuarios++;
                reproducoesFree += u.getNumeroDeReproducoes();
            } else if (u instanceof UsuarioPremium) {
                premiumUsuarios++;
            }
        }

        int reproducoesPremium = totalReproducoes - reproducoesFree;
        double percentualFree = (totalReproducoes > 0) ? (reproducoesFree * 100.0 / totalReproducoes) : 0.0;
        double percentualPremium = (totalReproducoes > 0) ? (reproducoesPremium * 100.0 / totalReproducoes) : 0.0;

        System.out.println("\n=== ESTATÍSTICAS DO SISTEMA ===");
        System.out.println("Total de usuários: " + totalUsuarios);
        System.out.println("- Free: " + freeUsuarios + " usuários");
        System.out.println("- Premium: " + premiumUsuarios + " usuários");
        System.out.println();
        System.out.println("Reproduções totais: " + totalReproducoes);
        System.out.printf("- Free: %d reproduções (%.1f%%)%n", reproducoesFree, percentualFree);
        System.out.printf("- Premium: %d reproduções (%.1f%%)%n", reproducoesPremium, percentualPremium);
        System.out.println();
        System.out.println("Anúncios exibidos (para usuários Free): " + UsuarioFree.getTotalAnunciosExibidos());
    }
}