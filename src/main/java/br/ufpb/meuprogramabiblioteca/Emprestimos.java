package br.ufpb.exercicio6.meuprogramabiblioteca;

public class Emprestimos{
    private Livro livro;
    private Usuario usuario;
    private String livroDevolvido;

    public Emprestimos(Livro livro, Usuario usuario, String livroDevolvido) {
        this.livro = livro;
        this.usuario = usuario;
        this.livroDevolvido = livroDevolvido;
    }

    public Livro getLivro() {
        return livro;
    }
    public String getCpf(){
        return usuario.getCpf();
    }

    public void setLivro(Livro livro) {
        this.livro = livro;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public String getLivroDevolvido() {
        return livroDevolvido;
    }

    public void setLivroDevolvido(String livroDevolvido) {
        this.livroDevolvido = livroDevolvido;
    }

    @Override
    public String toString() {
        return "Emprestimo do: " + livro +
                "\nEmprestado ao " + usuario +
                "\nCom status de devolução: " + livroDevolvido;
    }
}
