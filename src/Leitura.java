import java.util.Scanner;

public class Leitura {
    public static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);

        System.out.println("Digite o seu filme favorito: ");
        String filmeFavorito = leitura.nextLine();

        System.out.println("Digite o seu ano de lancamento: ");
        int anoDeLancamento = leitura.nextInt();

        System.out.println("Diga a usa avaliação para o filme de 0 a 10:");
        double avaliacao = leitura.nextDouble();

        System.out.println(filmeFavorito);
        System.out.println(anoDeLancamento);
        System.out.println(avaliacao);
    }
}
