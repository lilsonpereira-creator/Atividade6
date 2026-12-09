package br.ufpb.exercicio6.meuprogramabiblioteca;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.List;
public class MeuSistemaBiblioteca {

    List<Usuario> listaUsuarios = new ArrayList<Usuario>();
    List<Livro> listaDeLivros = new ArrayList();
    List<Emprestimos> listaDeEmprestimos = new ArrayList();

    public void cadastramentoDeLivros(Scanner leitor){
        System.out.println("Digite o nome do autor do livro: ");
        String autor = leitor.nextLine();
        System.out.println("Digite o título do livro: ");
        String titulo = leitor.nextLine();
        System.out.println("Digite a editora do livro: ");
        String editora = leitor.nextLine();
        System.out.println("Digite o ano de publicação do livro: ");
        int anoDePublicacao = leitor.nextInt();
        Livro livro = new Livro(autor, titulo, editora, anoDePublicacao);
        listaDeLivros.add(livro);
        System.out.println("Cadastro de livro efetuado com sucesso!");

    }

    public void emprestimoDelivro(Scanner leitor) {

        System.out.println("O usuário já tem cadastro? ");
        String resposta = leitor.nextLine();
        if (resposta.equalsIgnoreCase("sim")) {
            System.out.println("Digite o CPF do usuário: ");
            String cpfBusca = leitor.nextLine();
            Usuario usuarioProcurado = null;
            for(Usuario usuario : listaUsuarios) {
                if (usuario.getCpf().equals(cpfBusca)) {
                    usuarioProcurado = usuario;
                    break;
                }
            }

            if(usuarioProcurado == null) {
                System.out.println("Esse CPF não está cadastrado no sistema.");
                return;
            }

            System.out.println("Digite o título do livro que quer emprestado: ");
            String tituloBusca = leitor.nextLine();
            Livro livroBuscado = null;
            for (Livro livro : listaDeLivros) {
                if (livro.getTitulo().toLowerCase().contains(tituloBusca.toLowerCase())) {
                    livroBuscado = livro;
                    break;
                }
            }
            if(livroBuscado == null) {
                System.out.println("Livro não encontrado.");
                return;
            }
            Emprestimos emprestimos = new Emprestimos(livroBuscado, usuarioProcurado, " Não devolvido");
            listaDeEmprestimos.add(emprestimos);
            System.out.println("Empréstimo efetivado com sucesso!");

        }else{
            System.out.println("É preciso ter cadastro para conseguir empréstimos! Para cadastrar: ");
            cadastrarNovoUsuario(leitor);
        }
    }
    public void cadastrarNovoUsuario(Scanner leitor) {
        System.out.println("Digite o nome do usuário: ");
        String nomeDoUsuario = leitor.nextLine();
        System.out.println("Digite o CPF: ");
        String cpf = leitor.nextLine();
        System.out.println("Digite o nome da rua onde o usuário mora: ");
        String rua = leitor.nextLine();
        System.out.println("Digite o número da residência: ");
        int numero = leitor.nextInt();
        leitor.nextLine();
        System.out.println("Digite o nome do bairro: ");
        String bairro = leitor.nextLine();
        System.out.println("Digite o nome da cidade: ");
        String cidade = leitor.nextLine();
        System.out.println("Digite o nome do estado: ");
        String estado = leitor.nextLine();

        Usuario novoUsuario = new Usuario(nomeDoUsuario, cpf, rua, numero, bairro, cidade, estado);
        listaUsuarios.add(novoUsuario);
        System.out.println("Cadastro de usuário efetuado com sucesso!");
    }


    public void listarUsuarios() {
        if (listaUsuarios.isEmpty()) {
            System.out.println("A lista de cadastro está vazia");
        }
        for (Usuario usuario : listaUsuarios) {
            System.out.println(usuario);
        }
    }

    public void devolucaoEmprestimo(Scanner leitor) {
        if(listaDeEmprestimos.isEmpty()){
            System.out.println("A lista está vazia, não há empréstimos para devolução!");
            return;
        }
        System.out.println("Digite o CPF do usuário: ");
        String cpfBusca = leitor.nextLine();
        boolean emprestimoPendente = false;

        for(Emprestimos emprestimo : listaDeEmprestimos) {
            if (emprestimo.getCpf().equals(cpfBusca) && emprestimo.getLivroDevolvido().equals("Não devolvido")) {
                emprestimo.setLivroDevolvido("Devolvido");
                emprestimoPendente = true;
                System.out.println("Devolução registrada!");
            }
        }
        if(emprestimoPendente == false){
            System.out.println("Esse CPF não tem empréstimos pendentes.");
        }
    }

    public void listarLivros() {
        if (listaDeLivros.isEmpty()){
            System.out.println("A lista de livros está vazia!");
        }
        for (Livro livro : listaDeLivros) {
            System.out.println(livro);
        }
    }

    public void listarTodosOsEmprestimos() {
        if (listaDeEmprestimos.isEmpty()){
            System.out.println("A lista de empréstimos está vazia!");
        }
        for (Emprestimos emprestimo : listaDeEmprestimos) {
            System.out.println(emprestimo);
        }
    }
}
