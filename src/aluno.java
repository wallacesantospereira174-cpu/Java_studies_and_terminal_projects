public class aluno {
    String nome;
    int idade, nota, nota2, nota3, matricula;

    public aluno(String nome, int idade, int nota, int nota2, int nota3, int matricula) {
        this.nome = nome;
        this.idade = idade;
        this.nota = nota;
        this.nota2 = nota2;
        this.nota3 = nota3;
        this.matricula = matricula;

    }
    /*public void print(){
        System.out.println("Nome:" + nome);
        System.out.println("Idade:" + idade);
        System.out.println("Nota:" + nota);
    }*/

    public void media() {
        float soma = (nota + nota2 + nota3) / 3;
        if (soma >= 7) {
            System.out.println("Aluno aprovado:" + nome);
            System.out.println("Aluno aprovado:" + soma);

        } else if (soma >= 4) {
            System.out.println("Aluno recuperação:" + nome);
            System.out.println("Aluno aprovado:" + soma);
        } else {
            System.out.println("Aluno reprovado:" + nome);
            System.out.println("Aluno aprovado:" + soma);
        }
    }











}