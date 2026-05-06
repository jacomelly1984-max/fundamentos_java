import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        
        String nomeFuncionario;
        int anosDeEmpresa;
        Scanner teclado = new Scanner(System.in);
        double bonus;
        int opcao;

        do {

        System.out.println("digite a operacao:");
        System.out.println("1 - calcular bonus");
        System.out.println("2 - sair do sistema");
        
        opcao = teclado.nextInt();

        teclado.nextLine();

        switch (opcao){
            case 1:
                System.out.println("digite o nome do funcionario: ");
                nomeFuncionario = teclado.nextLine();

                System.out.println("quantos anos de empresa tem esse funcionario? ");
                anosDeEmpresa = teclado.nextInt();

                bonus = calcularPremio(anosDeEmpresa);

                if (nomeFuncionario.equals("gerente")){

            }
                System.out.println("bonus de R$" + bonus);
                break;
            case 2:
                    System.out.println("saindo...");
                    break;
                    default:
                    System.out.println("operacao invalida!");
            }

        }while (opcao !=2);
      
    }
    public static void operacao1 (){
        String nomeFuncionario;
        double bonus;
        int anosDeEmpresa;
        Scanner  teclado = new Scanner(System.in);
    
        
        System.out.println("digite o nome do funcionario: ");
                nomeFuncionario = teclado.nextLine();

                System.out.println("quantos anos de empresa tem esse funcionario? ");
                anosDeEmpresa = teclado.nextInt();

                bonus = calcularPremio(anosDeEmpresa);

                if (nomeFuncionario.equals("gerente")){
                    bonus = bonus + 1000;
                }
                System.out.println("bonus de R$ + bonus");
    }
    public static double calcularPremio(int anosTrabalhados) {
        return anosTrabalhados * 200;
    }

}
