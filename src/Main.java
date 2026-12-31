import java.util.HashMap;
import java.util.Scanner;

public class Main {
    static Scanner entrada = new Scanner(System.in);
    public static void menu() {
        System.out.println("1 - Cadastrar aluno");
        System.out.println("2 - Buscar aluno");
        System.out.println("3 - Verificar aprovação");
        System.out.println("0 - Sair");
    }

    public static void cadastrar_aluno(HashMap<Integer, aluno> alunos){

        System.out.println("Digite seu nome:");
        String nome  = entrada.nextLine();
        System.out.println("Digite sua idade:\n");
        int idade = entrada.nextInt();
        System.out.println("Digite sua nota:\n");
        int nota = entrada.nextInt();
        System.out.println("Digite sua nota2:\n");
        int nota2 = entrada.nextInt();
        System.out.println("Digite sua nota3:\n");
        int nota3 = entrada.nextInt();
        System.out.println("Digite sua matricula:\n");
        int matricula = entrada.nextInt();
        if(alunos.containsKey(matricula)){
            System.out.println("Essa matrícula já está cadastrada!");
            return;

        }

        aluno aluno1 = new aluno (nome, idade, nota,nota2,nota3,matricula);
        alunos.put(aluno1.matricula, aluno1);
    }
    public static void buscar_aluno(HashMap<Integer, aluno> alunos) {

        System.out.println("Digite a matrícula do aluno:\n");
        int matricula = entrada.nextInt();

        aluno encontrado = alunos.get(matricula);

        if (encontrado != null) {
            System.out.println("Aluno encontrado!");
            System.out.println("Nome: " + encontrado.nome);
            System.out.println("Idade: " + encontrado.idade);
            System.out.println("Matrícula: " + encontrado.matricula);
        } else {
            System.out.println("Não encontramos nenhum aluno com essa matrícula!");
        }
    }
    public static void main(String[] args) {
        HashMap<Integer, aluno> alunos = new HashMap<>();
       /* aluno aluno1 =  new aluno ("wallace", 20, 10, 5, 7, 657152);
        alunos.put(aluno1.matricula, aluno1);*/


        while(true){
            menu();
            int opcao = entrada.nextInt();

            switch (opcao) {
                case 1:
                    entrada.nextLine();
                    cadastrar_aluno(alunos);

                    break;

                case 2:
                    buscar_aluno(alunos);
                    break;
                case 0:
                    System.out.println("Saindo do sistema...");
                    return;

                default:
                    System.out.println("Opção inválida!");
            }

        }
    }
}