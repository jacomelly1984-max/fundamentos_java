import java.util.Scanner;

public class Login.java {
    public static void main(String[] args) throws Exception {


    String senhacorreta = "java123";
    String senhadigitada;
    Scanner teclado = new Scanner(System.in);
    
    do {
        System.out.println("digite a senha: ");
        senhadigitada = teclado.nextLine();
    while (!senhadigitada.equals(senhacorreta));

    System.out.println("acesso liberado");
    
    teclado.close();
    
}   
    
}
