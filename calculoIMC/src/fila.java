import java.util.Scanner;

public class fila {
    public static void main(String[] args) {
        
        int idade;
        String gestante;
        String pcd;

        Scanner teclado = new Scanner(System.in);
        System.out.println("qual sua idade?");
        idade = teclado.nextInt();

        teclado.nextLine();

        System.out.println("voce é gestante?");
        gestante = teclado.nextLine();
        System.out.println("voce é pcd?");
        pcd = teclado.nextLine();

        if (idade >=65 || gestante.equals("sim") || pcd.equals("sim")){
            System.out.println("fila prioritaria");
        } else {
            System.out.println("fila comum");
        }
    }
}
