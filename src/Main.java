//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("Bem vindo ao Screen Match");
        System.out.println("Filme: Top Gun: Maverick");

        int anoDeLancamento = 2022;
        System.out.println("Ano de lançamento: " + anoDeLancamento);
        boolean incluidoNoPlano = false;
        double notaDoFilme = 7.5;

        double media = (9.8 + 7.8 + 9.9) / 3;
        System.out.println("Media: " + media);
        String sinopse;
        sinopse = """
                    Filme Top Gun
                    Filme de aventura com galã dos anos 80
                    Muito bom!
                    Ano de lançamento
                """ + anoDeLancamento;
        System.out.println("Sinopse: " + sinopse);

        int classificacao = (int) (media / 2);
        System.out.println(classificacao);
    }
}