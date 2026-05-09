public class UsuarioFree extends Usuario {
    private int limiteReproducoes = 30; // Limite diário de reproduções
    private int contadorReproducoes = 0; // Reproduções realizadas
    private static int totalAnunciosExibidos = 0; // Número total de anúncios exibidos para todos os usuários Free

    public UsuarioFree(String nome) {
        super(nome);
    }

    @Override
    public void reproduzirMusica(Musica musica) {
        if (contadorReproducoes < limiteReproducoes) {
            contadorReproducoes++;
            historico.add(musica);
            super.reproduzirMusica(musica); // Incrementa reproduções globais
            System.out.println("Reproduzindo (qualidade normal): " + musica.getTitulo());

            // Exibe anúncio a cada 5 músicas reproduzidas
            if (contadorReproducoes % 5 == 0) {
                totalAnunciosExibidos++;
                System.out.println("🎵 Anúncio: Faça upgrade para Premium!");
            }
        } else {
            System.out.println("⚠️ Limite diário de reproduções atingido! Faça upgrade para Premium.");
        }
    }

    public static int getTotalAnunciosExibidos() {
        return totalAnunciosExibidos;
    }

    public void menuFree(BibliotecaMusical biblioteca) {
    }
}