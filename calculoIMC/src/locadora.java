import java

import java.util.Scanner;util.Scanner;

public class locadora {
    public static void main(String[] args) {
        
        int idade;
        String cnhvalida;

        Scanner teclado = new Scanner(System.in);
        System.out.println("qual sua idade");
        idade = teclado.nextInt();

        teclado.nextLine();

        System.out.println("voce possui cnh valida?");
        cnhvalida = teclado.nextLine();

        if (idade >= 21 && cnhvalida.equals("sim")) {
            System.out.println("voce pode alugar um carro!");

     }  else {
        System.out.println("voce nao pode alugar um carro");
     }  
    
}
