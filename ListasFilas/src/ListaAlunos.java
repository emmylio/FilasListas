import java.util.ArrayList;
import java.util.Scanner;

class Aluno {
    String nome;
    String matricula;
    String dataNascimento;

    public Aluno(String nome, String matricula, String dataNascimento) {
        this.nome = nome;
        this.matricula = matricula;
        this.dataNascimento = dataNascimento;
    }

    @Override
    public String toString() {
        return "Nome: " + nome + " | Matrícula: " + matricula + " | Nascimento: " + dataNascimento;
    }
}

public class ListaAlunos {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Aluno> alunos = new ArrayList<>();

        int opcao;
        do {
            System.out.println("\n=== MENU ALUNOS ===");
            System.out.println("1 - Cadastrar");
            System.out.println("2 - Listar todos");
            System.out.println("3 - Pesquisar");
            System.out.println("4 - Remover");
            System.out.println("5 - Sair");
            System.out.print("Opção: ");
            opcao = sc.nextInt();
            sc.nextLine(); // limpar buffer

            switch (opcao) {
                case 1:
                    System.out.print("Nome: ");
                    String nome = sc.nextLine();
                    System.out.print("Matrícula: ");
                    String matricula = sc.nextLine();
                    System.out.print("Data de Nascimento: ");
                    String dataNasc = sc.nextLine();
                    alunos.add(new Aluno(nome, matricula, dataNasc));
                    System.out.println("Aluno cadastrado com sucesso!");
                    break;

                case 2:
                    System.out.println("\n--- Lista de Alunos ---");
                    for (Aluno a : alunos) {
                        System.out.println(a);
                    }
                    break;

                case 3:
                    System.out.print("Digite a matrícula para pesquisar: ");
                    String matPesq = sc.nextLine();
                    boolean encontrado = false;
                    for (Aluno a : alunos) {
                        if (a.matricula.equals(matPesq)) {
                            System.out.println("Aluno encontrado: " + a);
                            encontrado = true;
                            break;
                        }
                    }
                    if (!encontrado) System.out.println("Aluno não encontrado!");
                    break;

                case 4:
                    System.out.print("Digite a matrícula para remover: ");
                    String matRem = sc.nextLine();
                    Aluno remover = null;
                    for (Aluno a : alunos) {
                        if (a.matricula.equals(matRem)) {
                            remover = a;
                            break;
                        }
                    }
                    if (remover != null) {
                        alunos.remove(remover);
                        System.out.println("Aluno removido com sucesso!");
                    } else {
                        System.out.println("Aluno não encontrado!");
                    }
                    break;

                case 5:
                    System.out.println("Encerrando...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 5);

        sc.close();
    }
}
