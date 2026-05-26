import java.util.ArrayList;
import java.util.Scanner;

/*
========================================
EXEMPLO 1 - HERANÇA (ACOPLAMENTO FORTE)
========================================
*/

class Pessoa {

    protected String nome;

    public Pessoa(String nome) {
        this.nome = nome;
    }

    public void exibirInformacoes() {
        System.out.println("Nome: " + nome);
    }
}

class AlunoHeranca extends Pessoa {

    private String curso;

    public AlunoHeranca(String nome, String curso) {
        super(nome);
        this.curso = curso;
    }

    @Override
    public void exibirInformacoes() {
        System.out.println("===== HERANÇA =====");
        System.out.println("Aluno: " + nome);
        System.out.println("Curso: " + curso);
    }
}

/*
========================================
EXEMPLO 2 - COMPOSIÇÃO (BAIXO ACOPLAMENTO)
========================================
*/

class Endereco {

    private String cidade;

    public Endereco(String cidade) {
        this.cidade = cidade;
    }

    public String getCidade() {
        return cidade;
    }
}

class AlunoComposicao {

    private String nome;
    private String curso;

    // COMPOSIÇÃO
    private Endereco endereco;

    public AlunoComposicao(String nome, String curso, Endereco endereco) {
        this.nome = nome;
        this.curso = curso;
        this.endereco = endereco;
    }

    public void exibirInformacoes() {

        System.out.println("===== COMPOSIÇÃO =====");
        System.out.println("Aluno: " + nome);
        System.out.println("Curso: " + curso);
        System.out.println("Cidade: " + endereco.getCidade());
    }
}

/*
========================================
SISTEMA PRINCIPAL
========================================
*/

public class Main {

    static Scanner scanner = new Scanner(System.in);

    static ArrayList<AlunoHeranca> alunosHeranca = new ArrayList<>();
    static ArrayList<AlunoComposicao> alunosComposicao = new ArrayList<>();

    public static void main(String[] args) {

        int opcao;

        do {

            limparTela();

            System.out.println("=================================");
            System.out.println(" SISTEMA - HERANÇA X COMPOSIÇÃO ");
            System.out.println("=================================");
            System.out.println("1 - Cadastrar aluno (Herança)");
            System.out.println("2 - Cadastrar aluno (Composição)");
            System.out.println("3 - Listar alunos Herança");
            System.out.println("4 - Listar alunos Composição");
            System.out.println("5 - Comparar conceitos");
            System.out.println("6 - Sair");
            System.out.print("Escolha uma opção: ");

            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {

                case 1:
                    cadastrarAlunoHeranca();
                    break;

                case 2:
                    cadastrarAlunoComposicao();
                    break;

                case 3:
                    listarHeranca();
                    break;

                case 4:
                    listarComposicao();
                    break;

                case 5:
                    mostrarComparacao();
                    break;

                case 6:
                    System.out.println("\nEncerrando sistema...");
                    break;

                default:
                    System.out.println("\nOpção inválida.");
            }

            if (opcao != 6) {
                pausarSistema();
            }

        } while (opcao != 6);

        scanner.close();
    }

    /*
    ========================================
    CADASTRO HERANÇA
    ========================================
    */

    public static void cadastrarAlunoHeranca() {

        System.out.println("\n===== CADASTRO HERANÇA =====");

        System.out.print("Digite o nome do aluno: ");
        String nome = scanner.nextLine();

        System.out.print("Digite o curso: ");
        String curso = scanner.nextLine();

        AlunoHeranca aluno = new AlunoHeranca(nome, curso);

        alunosHeranca.add(aluno);

        System.out.println("\nAluno cadastrado com sucesso!");
    }

    /*
    ========================================
    CADASTRO COMPOSIÇÃO
    ========================================
    */

    public static void cadastrarAlunoComposicao() {

        System.out.println("\n===== CADASTRO COMPOSIÇÃO =====");

        System.out.print("Digite o nome do aluno: ");
        String nome = scanner.nextLine();

        System.out.print("Digite o curso: ");
        String curso = scanner.nextLine();

        System.out.print("Digite a cidade: ");
        String cidade = scanner.nextLine();

        Endereco endereco = new Endereco(cidade);

        AlunoComposicao aluno =
                new AlunoComposicao(nome, curso, endereco);

        alunosComposicao.add(aluno);

        System.out.println("\nAluno cadastrado com sucesso!");
    }

    /*
    ========================================
    LISTAR HERANÇA
    ========================================
    */

    public static void listarHeranca() {

        System.out.println("\n===== LISTA HERANÇA =====");

        if (alunosHeranca.isEmpty()) {

            System.out.println("Nenhum aluno cadastrado.");

        } else {

            for (AlunoHeranca aluno : alunosHeranca) {
                aluno.exibirInformacoes();
                System.out.println();
            }
        }
    }

    /*
    ========================================
    LISTAR COMPOSIÇÃO
    ========================================
    */

    public static void listarComposicao() {

        System.out.println("\n===== LISTA COMPOSIÇÃO =====");

        if (alunosComposicao.isEmpty()) {

            System.out.println("Nenhum aluno cadastrado.");

        } else {

            for (AlunoComposicao aluno : alunosComposicao) {
                aluno.exibirInformacoes();
                System.out.println();
            }
        }
    }

    /*
    ========================================
    COMPARAÇÃO
    ========================================
    */

    public static void mostrarComparacao() {

        System.out.println("\n===== COMPARAÇÃO =====");

        System.out.println("\nHERANÇA:");
        System.out.println("- Maior reutilização direta.");
        System.out.println("- Pode gerar acoplamento forte.");
        System.out.println("- Alterações na classe pai afetam subclasses.");

        System.out.println("\nCOMPOSIÇÃO:");
        System.out.println("- Menor acoplamento.");
        System.out.println("- Maior flexibilidade.");
        System.out.println("- Objetos independentes.");
    }

    /*
    ========================================
    PAUSAR SISTEMA
    ========================================
    */

    public static void pausarSistema() {

        System.out.println("\nPressione ENTER para continuar...");
        scanner.nextLine();
    }

    /*
    ========================================
    LIMPAR TELA
    ========================================
    */

    public static void limparTela() {

        for (int i = 0; i < 3; i++) {
            System.out.println();
        }
    }
}