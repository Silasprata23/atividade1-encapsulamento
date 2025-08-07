import java.util.Scanner;

public class Venda {

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Produto pd = new Produto();

        System.out.println("=============================");
        System.out.println("========Olá Bem vindo========");
        System.out.println("O valor do " + pd.getNome() + " é custa:" + pd.getPreco() );

        System.out.println("Digite o desconto em percentual");
        pd.des(sc.nextDouble());






    }
}
