package br.ufpb.exercicio6.meuprogramabiblioteca;
import java.util.Scanner;

public class Biblioteca {
    public static void main(String[] args){
        Scanner leitor = new Scanner(System.in);
        MeuSistemaBiblioteca sistema = new MeuSistemaBiblioteca();


        boolean continuar = true;
        while (continuar){
            System.out.println("\nDigite uma opcão: " +
                    "\n1. Cadastrar livro " +
                    "\n2. Cadastrar usuário " +
                    "\n3. Empréstimo " +
                    "\n4. Devolução " +
                    "\n5. Listar livros " +
                    "\n6. Listar Usuários Cadastrados " +
                    "\n7. Listar Empréstimos"+
                    "\n8. Sair");
            int opcao = leitor.nextInt();
            leitor.nextLine();
            switch (opcao){
                case 1:
                    sistema.cadastramentoDeLivros(leitor);
                    break;
                case 2:
                    sistema.cadastrarNovoUsuario(leitor);
                    break;
                case 3:
                    sistema.emprestimoDelivro(leitor);
                    break;
                case 4:
                    sistema.devolucaoEmprestimo(leitor);
                    break;
                case 5:
                    sistema.listarLivros();
                    break;
                case 6:
                    sistema.listarUsuarios();
                    break;
                case 7:
                    sistema.listarTodosOsEmprestimos();
                    break;
                    case 8:
                        System.out.println("Programa encerrado. Tchau!");
                        return;
                default:
                    System.out.println("Opção inválida! Digite um número maior que zero e menor que nove.");

            }
        }
    }
}
