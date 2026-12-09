package br.ufpb.agenda;

public class ContatosFamiliares extends Contato {
    private String parentesco;

    public ContatosFamiliares(String nome, String parentesco, Endereco endereco, String telefone) {
        super(nome, endereco, telefone);
        this.parentesco = parentesco;
    }

    public ContatosFamiliares() {
        super();
        this.parentesco = "";
    }

    public String getParentesco() {
        return parentesco;
    }

    public void setParentesco(String parentesco) {
        this.parentesco = parentesco;
    }

    @Override
    public String toString() {
        return "Contato Familiar [nome=" + getNome() +
                ", parentesco=" + this.parentesco +
                ", endereco=" + getEndereco().toString() +
                ", telefone=" + getTelefone() + "]";
    }
}