import java.util.Random;
import java.util.Scanner;

public class JogoAdvinhacao {
    public static void main(String[] args) {
        int numeroAleatorio = new Random().nextInt(100);
        int tentativas = 0;
        int numeroDigitado = 0;
        Scanner leitura = new Scanner(System.in);

        while(tentativas < 5){
            System.out.println("Digite um número entre 0 e 100:");
            numeroDigitado = leitura.nextInt();
            tentativas++;
            if(numeroDigitado == numeroAleatorio){
                System.out.println("Você acertou!! O número é: " + numeroAleatorio);
                break;
            }else if (numeroDigitado < numeroAleatorio){
                System.out.println("O número é maior ");
            }else {
                System.out.println("O número é menor ");
            }
        }
        if (tentativas == 5 && numeroDigitado != numeroAleatorio){
            System.out.println("Você atingiu o número de tentativas, o número era: " + numeroAleatorio);
        }
    }
}
