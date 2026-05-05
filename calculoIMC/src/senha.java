import java.util.Scanner;

public class senha {
    public static void main(String[] args) {
        
        String senhaDigitada, senhaCorreta = "admin123";

        Scanner teclado = new Scanner(System.in);

        System.out.println("digite a senha correta: ");

        senhaDigitada = teclado.nextLine();

        if (senhaDigitada.equals(senhaCorreta)) {
            System.out.println("login aprovado!");
        }
        else {
            System.out.println("senha incorreta! acesso negado");
        }
    }
}
