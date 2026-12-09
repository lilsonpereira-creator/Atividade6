package br.ufpb.exercicio6.meuprogramabiblioteca;

public class Livro {
    private String autor;
    private String titulo;
    private String editora;
    private int anoDePublicacao;

    public Livro(String autor, String titulo, String editora, int anoDePublicacao) {
        this.autor = autor;
        this.titulo = titulo;
        this.editora = editora;
        this.anoDePublicacao = anoDePublicacao;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getEditora() {
        return editora;
    }

    public void setEditora(String editora) {
        this.editora = editora;
    }

    public int getAnoDePublicacao() {
        return anoDePublicacao;
    }

    public void setAnoDePublicacao(int anoDePublicacao) {
        this.anoDePublicacao = anoDePublicacao;
    }

    @Override
    public String toString() {
        return "Livro: " + titulo +
                "\nDa autoria de: " + autor +
                "\nPublicado pela editora: " + editora +
                "\nLançado em: " + anoDePublicacao;
    }
}
