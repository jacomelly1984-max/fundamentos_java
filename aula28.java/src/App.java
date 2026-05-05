import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        
        Scanner teclado = new Scanner(System.in);
            String resposta;
            int aprovadas = 0;
            int reprovadas = 0;
        
        for (int i = 1; i <= 10; i++) {
            System.out.println(i + ". A peca passou no teste (sim/nao)? ");
            resposta = teclado.nextLine();
            
        if (resposta.equals("sim")) {
                aprovadas = aprovadas + 1;
            } else if (resposta.equals("nao")) {
                reprovadas = reprovadas + 1;
            } else {
                System.out.println("Resposta inválida! Esta peça não será contabilizada.");    
            }
            
        }
            
            System.out.println("Peças Aprovadas: " + aprovadas);
            System.out.println("Peças Reprovadas: " + reprovadas);
        
        teclado.close();
    }
}
