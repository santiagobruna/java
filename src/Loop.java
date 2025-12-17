import java.util.Scanner;

public class Loop {
    public static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);
        double mediaAvaliacao = 0;
        double nota = 0;
        int totalDeNotas = 0;

        /* for (int i = 0; i < 3; i++) {
            System.out.println("Diga a usa avaliação para o filme de 0 a 10:");
            nota = leitura.nextDouble();
            mediaAvaliacao += nota;
        } */

        while (nota != -1) {
            System.out.println("Diga a usa avaliação para o filme de 0 a 10:");
            nota = leitura.nextDouble();
            if (nota != -1) {
                mediaAvaliacao += nota;
                totalDeNotas++;
            }
        }
        System.out.println("Média de avaliações " + mediaAvaliacao/totalDeNotas);

    }
}
