public class cartao {
    public static void main(String[] args) {
        

        double saldo = 500.0;
        String statuscartao = "ativo";

        if (saldo >= 100 && statuscartao.equals("ativo")) {
            System.out.println("compra concluida");
    }  else if saldo >= 100 && statuscartao.equals("inativo") {
        System.out.println("ligue para o banco");
        else {
            System.out.println("compra negada!");
        }
    }
    }
}
