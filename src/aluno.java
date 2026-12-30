public class aluno {
    String nome;
    int idade,nota;

    public aluno(String nome, int idade, int nota){
        this.nome = nome;
        this.idade = idade;
        this.nota = nota;

    }
    public void print(){
        System.out.println("Nome:" + nome);
        System.out.println("Idade:" + idade);
        System.out.println("Nota:" + nota);
    }




}