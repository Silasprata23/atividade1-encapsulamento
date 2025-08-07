public class Produto {

    private String nome = "celular"  ;
    private double preco = 2000;
    public double desconto;

    public void des( double desconto){
         double a = preco * desconto;
         if (preco < a){
             double precof = preco - (a / 100);
             System.out.println("O valor do produto com desconto é " + precof);
             System.out.println("O valor do desconto é " + (a /100));
         }else {
             System.out.println("O valor do desconto não e valido ");
         }
    }

  public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }
}
