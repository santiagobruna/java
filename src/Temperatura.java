public class Temperatura {
    public static void main(String[] args) {
        // Escreva um programa que converta uma temperatura em graus Celsius para Fahrenheit
        double celsius = 30;
        double fahrenheit = (celsius * 1.8) + 32;
        String mensagem = String.format("A temperatura de %f Celsius é equivalente a %f Fahrenheit", celsius, fahrenheit);
        System.out.println(mensagem);

        int farenheitInteira = (int) fahrenheit;
        System.out.println("A temperatura em Fahrenheit inteira é: " + farenheitInteira);
    }
}
