import java.util.Scanner;

public class restaurante {
    
    public static void main(String[] args) throws Exception {

        double valororiginal;
        int pessoas;
        int taxadeservico;
        double valorfinal;
        double totalporpessoa;

        Scanner teclado = new Scanner(System.in);

        System.out.println("digite o valor total da conta:");
        valororiginal = teclado.nextDouble();

        System.out.println("qual o valor da taxa?");
        taxadeservico = teclado.nextInt();

        System.out.println("valor final da conta");
        valortotal = teclado.nextDouble();

        System.out.println("total por pessoa: ");
        totalporpessoa = teclado.nextDouble();

        valorfinal = valororiginal + (valorfinal) * (taxadeservico / totalporpessoa);

        System.out.println("o valor total por pessoa é de:");
    }
}
