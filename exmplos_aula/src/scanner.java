import java.util.Scanner;

public class scanner {
  public static void main(String[] args) throws Exception {
    
    String nome;
    int idade;
    double altura;

    String cidade;

    
    Scanner teclado = new Scanner(System.in);

    nome = teclado.nextLine();
    System.out.println("qual seu nome?");
    nome = teclado.nextLine();
    System.out.println("ola, " + nome);

    System.out.println("qual sua idaded?");
    idade = teclado.nextInt();
    System.out.println("voce tem " + idade + " anos");
    teclado.nextLine();

    System.out.println("qual sua altura?");
    altura = teclado.nextDouble();
    System.out.println("voce tem " + altura);

    teclado.nextLine();

    System.out.println("qual cidade voce mora? ");
    cidade = teclado.nextLine();
    System.out.println("voce mora em" + cidade);


  }
}
