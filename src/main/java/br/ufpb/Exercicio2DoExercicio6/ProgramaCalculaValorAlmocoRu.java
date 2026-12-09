package br.ufpb.Exercicio2DoExercicio6;
import java.util.Scanner;

public class ProgramaCalculaValorAlmocoRu {
    public static int contaRefeicoesAlmoco(RefeicaoRealizada[] refeicoes) {
        int contAlmoco = 0;
        for (int k = 0; k < refeicoes.length; k++) {
            if (refeicoes[k] != null && refeicoes[k].getTipoRefeicao().equalsIgnoreCase("ALMOÇO")) {
                contAlmoco++;
            }
        }
        return contAlmoco;
    }


    public static double calculaValorTotalAlmocos(int quantidadeAlmocos, double precoAlmoco) {
        double valorTotal = 0.0;
        for (int k = 0; k < quantidadeAlmocos; k++) {
            valorTotal += precoAlmoco;
        }
        return valorTotal;
    }

    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        System.out.println("Quantas refeições foram servidas hoje?");
        int totalRefeicoes = Integer.parseInt(leitor.nextLine());
        RefeicaoRealizada[] refeicoes = new RefeicaoRealizada[totalRefeicoes];

        for (int k = 0; k < totalRefeicoes; k++) {
            System.out.println("Qual a matrícula do(a) aluno(a)? ");
            String matricula = leitor.nextLine();
            System.out.println("Qual o tipo de refeição? CAFÉ, ALMOÇO ou JANTAR");
            String tipoRefeicao = leitor.nextLine();
            refeicoes[k] = new RefeicaoRealizada(matricula,tipoRefeicao);
        }

        System.out.println("Qual o preço de cada refeição do tipo ALMOÇO?");
        double precoAlmoco = Double.parseDouble(leitor.nextLine());

        // Chamando o método que retorna int (quantidade de almoços)
        int quantAlmocos = contaRefeicoesAlmoco(refeicoes);

        // Chamando o método que retorna double (valor total gasto)
        double totalGasto = calculaValorTotalAlmocos(quantAlmocos, precoAlmoco);

        System.out.println("Quantidade de refeições do tipo ALMOÇO realizadas: " + quantAlmocos);
        System.out.printf("Valor total gasto pelo RU com almoços: R$ %.2f\n", totalGasto);

        leitor.close();
    }
}
