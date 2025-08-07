public class Dados {

    private String nome ;
    private int idade;


    public void age(int idade){
        if(idade >=1){
            System.out.println("A idade do usuário " + idade);
        }else {
            System.out.println("A idade informada e invalida ");
        }
    }
    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
}
