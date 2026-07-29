import java.util.ArrayList;
import java.util.List;

public class FiltroCatalogo {
    public static void main(String[] args) {
        // Reutilizando a classe Filme e o catálogo do Exercício 2
        List<Filme> catalogo = new ArrayList<>();
        catalogo.add(new Filme("Matrix", 1999, 136));
        catalogo.add(new Filme("Interestelar", 2014, 169));
        catalogo.add(new Filme("A Chegada", 2016, 116));
        catalogo.add(new Filme("Blade Runner 2049", 2017, 164));
        catalogo.add(new Filme("O Senhor dos Anéis: A Sociedade do Anel", 2001, 178));
        catalogo.add(new Filme("Parasita", 2019, 132));

        int filmesApos2010 = 0;

        System.out.println("\n--- Análise de Duração e Lançamento ---");
        for (Filme filme : catalogo) {
            // Verificação da duração
            if (filme.duracaoMinutos > 120) {
                System.out.println(filme.titulo + " é um filme longo.");
            } else {
                System.out.println(filme.titulo + " tem duração padrão.");
            }

            // Contagem de filmes lançados a partir de 2010
            if (filme.anoLancamento >= 2010) {
                filmesApos2010++;
            }
        }

        System.out.println("\nTotal de filmes a partir de 2010: " + filmesApos2010);
    }
}
