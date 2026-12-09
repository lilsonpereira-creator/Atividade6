package br.ufpb.agenda;

import javax.swing.JOptionPane;

public class ProgramaAgenda {
    public static void main(String[] args) {
        int maxContatos = 1000;
        AgendaEnderecos agenda = new AgendaEnderecos(maxContatos);
        boolean sair = false;

        while (!sair) {
            String opcaoStr = JOptionPane.showInputDialog(
                    "Digite uma opção:\n"
                            + "1. Cadastrar contato\n"
                            + "2. Pesquisa endereço\n"
                            + "3. Pesquisa número de contatos do bairro\n"
                            + "4. Apaga contato\n"
                            + "5. Cadastrar contato de familiar\n"
                            + "6. Sair\n");

            if (opcaoStr == null) {
                break;
            }

            int opcao = Integer.parseInt(opcaoStr);

            switch (opcao) {
                case 1:
                    String nome = JOptionPane.showInputDialog("Qual o nome?");
                    String telefone = JOptionPane.showInputDialog("Qual o telefone?");
                    String logradouro = JOptionPane.showInputDialog("Qual o logradouro (Rua, Av...)?");
                    String numero = JOptionPane.showInputDialog("Qual o número?");
                    String bairro = JOptionPane.showInputDialog("Qual o bairro?");
                    String cidade = JOptionPane.showInputDialog("Qual a cidade?");
                    String estado = JOptionPane.showInputDialog("Qual o estado?");

                    Endereco end = new Endereco(logradouro, numero, bairro, cidade, estado);
                    Contato c = new Contato(nome, end, telefone);
                    agenda.cadastraContato(c);
                    break;

                case 2:
                    String nomeContato = JOptionPane.showInputDialog("Qual o nome do contato?");
                    Endereco enderecoAchado = agenda.pesquisaEndereco(nomeContato);
                    if (enderecoAchado != null) {
                        JOptionPane.showMessageDialog(null, enderecoAchado.toString());
                    } else {
                        JOptionPane.showMessageDialog(null, "Contato não encontrado");
                    }
                    break;

                case 3:
                    String nomeBairro = JOptionPane.showInputDialog("Qual bairro?");
                    int numContatosBairro = agenda.pesquisarQuantidadeDeContatosDoBairro(nomeBairro);
                    JOptionPane.showMessageDialog(null, "Quantidade: " + numContatosBairro);
                    break;

                case 4:
                    String nomeContatoApagar = JOptionPane.showInputDialog("Qual o nome do contato?");
                    boolean apagou = agenda.apagaContato(nomeContatoApagar);
                    if (apagou) {
                        JOptionPane.showMessageDialog(null, "Contato removido com sucesso");
                    } else {
                        JOptionPane.showMessageDialog(null, "Falha: Contato não encontrado.");
                    }
                    break;

                case 5:
                    nome = JOptionPane.showInputDialog("Qual o nome?");
                    String parentesco = JOptionPane.showInputDialog("Qual o parentesco?");
                    telefone = JOptionPane.showInputDialog("Qual o telefone?");
                    logradouro = JOptionPane.showInputDialog("Qual o logradouro (Rua, Av...)?");
                    numero = JOptionPane.showInputDialog("Qual o número?");
                    bairro = JOptionPane.showInputDialog("Qual o bairro?");
                    cidade = JOptionPane.showInputDialog("Qual a cidade?");
                    estado = JOptionPane.showInputDialog("Qual o estado?");

                    end = new Endereco(logradouro, numero, bairro, cidade, estado);
                    ContatosFamiliares cf = new ContatosFamiliares(nome, parentesco, end, telefone);
                    agenda.cadastraContato(cf);
                    break;

                case 6:
                    sair = true;
                    break;

                default:
                    JOptionPane.showMessageDialog(null, "Opção inválida!");
                    break;
            }
        }
        JOptionPane.showMessageDialog(null, "Até mais!");
    }
}