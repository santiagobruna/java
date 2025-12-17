public class Condicional {
    public static void main(String[] args) {
        int anoDeLancamento = 2022;
        boolean incluidoNoPlano = false;
        double notaDoFilme = 7.5;
        String tipoPlano = "plus";

        if(anoDeLancamento >= 2022){
            System.out.println("Lançamento que os clientes estão curtindo!");
        } else {
            System.out.println("Filme retrô  que vale a pena assistir!");
        }

        if(incluidoNoPlano || tipoPlano.equals("plus")){
            System.out.println("Está liberado!");
        } else {
            System.out.println("Deve pagar a locação!");
        }
    }
}
