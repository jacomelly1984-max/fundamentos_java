import java.util.Scanner;

public class conversor {
   public static void main(String[] args) throws Exception {

    int segundos;
    int horas;
    int minutos;
    int segundosrestantes;
  
    Scanner teclado = new Scanner(System.in);

    System.out.println( "digite um tempo em segundos:");
    segundos = teclado.nextInt();

    horas = segundos / 3600;
    segundosrestantes = segundos % 3600;
    minutos = segundosrestantes / 60;
    segundosrestantes = segundosrestantes % 60;

    System.out.println("tempo total " + horas + "h" + minutos + "min" + segundosrestantes + "s" );

    


   }
    

}

