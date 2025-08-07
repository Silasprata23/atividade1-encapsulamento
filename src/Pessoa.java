import java.util.Scanner;

public class Pessoa {

    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);
        Dados dados = new Dados();

        System.out.println("================================");
        System.out.println("Olá bem vindo.");
        System.out.print("Qual é o seu nome: ");
        dados.setNome(sc.next());

        System.out.print("Qual é a sua idade:");
        dados.age(sc.nextInt());

        System.out.println("O nome do usuário é " + dados.getNome() + " e sua idade é " + dados.getIdade());

    }
}
