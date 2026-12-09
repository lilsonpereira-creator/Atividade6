package br.ufpb.Exercicio1DoExercicio6;

import java.util.Scanner;

public class ProgramaDescontos {
    public static double calculaValorComDesconto(double valorProduto) {
        if (valorProduto < 50) {
            return valorProduto;
        } else if (valorProduto < 100) {
            return valorProduto - (valorProduto * 0.05);

        } else {
            return valorProduto - (valorProduto * 0.10);

        }
    }

    public static double calculaSomatorioDescontos(Produto[] produtos) {
        double somatorioDescontos = 0.0;
        for (int k = 0; k < produtos.length; k++) {
            if (produtos[k] != null) {
                double precoOriginal = produtos[k].getPreco();
                double valorComDesconto = calculaValorComDesconto(precoOriginal);
                somatorioDescontos += (precoOriginal - valorComDesconto);
            }
        }
        return somatorioDescontos;
    }

    public static String verificaProdutoComMaiorDesconto(Produto[] produtos) {
        String nomeMaiorDesconto = "";
        double maiorDesconto = 0.0;

        for (int k = 0; k < produtos.length; k++) {
            if (produtos[k] != null) {
                double precoOriginal = produtos[k].getPreco();
                double descontoAtual = precoOriginal - calculaValorComDesconto(precoOriginal);

                if (descontoAtual > maiorDesconto) {
                    maiorDesconto = descontoAtual;
                    nomeMaiorDesconto = produtos[k].getNome();
                }
            }
        }
        return nomeMaiorDesconto;
    }

    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        System.out.println("Quantos produtos você quer comprar?");
        int quant = Integer.parseInt(leitor.nextLine());
        Produto[] produtos = new Produto[quant];

        for (int k = 0; k < quant; k++) {
            Produto p = new Produto();
            System.out.println("Qual o nome do produto?");
            p.setNome(leitor.nextLine());
            System.out.println("Qual o preço original do produto?");
            p.setPreco(Double.parseDouble(leitor.nextLine()));
            double valorComDesconto = calculaValorComDesconto(p.getPreco());
            System.out.printf("O valor a pagar pelo produto é R$ %.2f\n", valorComDesconto);
            produtos[k] = p;
        }

        double somatorioDescontos = calculaSomatorioDescontos(produtos);
        System.out.printf("O somatório dos descontos foi de R$ %.2f\n", somatorioDescontos);

        String produtoMaiorDesconto = verificaProdutoComMaiorDesconto(produtos);
        System.out.println("O produto com maior desconto foi: " + produtoMaiorDesconto);

        leitor.close();
    }
}

