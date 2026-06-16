package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Exercício 1
        System.out.println("Digite seu nome:");
        String nome = sc.next();
        System.out.println("Digite sua idade:");
        int idade = sc.nextInt();
        System.out.println("Digite seu cargo:");
        String cargo = sc.next();
        // Resultado
        System.out.println("--- FICHA DE CADASTRO ---");
        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade);
        System.out.println("Cargo: " + cargo);

        // Exercício 2
        System.out.println("Qual a largura do terreno:");
        double largura = sc.nextDouble();
        System.out.println("Qual profundidade do terreno:");
        double profundidade = sc.nextDouble();
        double area = profundidade * largura;
        System.out.println("A área do terreno é: " + area + "m2");

        // Exercício 3
        double cotacaoDollar = 5.08;

        System.out.println("Qual valor da importação em Dólar?");
        double valorImportacao = sc.nextDouble();
        double conversao = valorImportacao * cotacaoDollar;
        System.out.println("Importação em reais: " + conversao);

        // Exercício 4
        System.out.println("Qual o valor total consumido?");
        double valorTotal = sc.nextDouble();
        double taxaServico = 0.1;
        double valorTaxa = valorTotal * taxaServico;
        System.out.println("Taxa de serviço: " + valorTaxa);
        System.out.println("Total: " + (valorTotal + valorTaxa));

        System.out.println("Valor da hora:");
        double valorHora = sc.nextDouble();
        System.out.println("Quantidade de horas:");
        int quantidadeHoras = sc.nextInt();
        double salarioBruto = valorHora * quantidadeHoras;
        double taxValeAlimentacao = salarioBruto * 0.06;
        System.out.println("Salário bruto: " + salarioBruto);
        System.out.println("Vale transporte: -" + taxValeAlimentacao);
        System.out.println("Salário líquido: " + (salarioBruto - taxValeAlimentacao));

        // Exercício 6
        System.out.println("Distância d aviagem:");
        double distancia = sc.nextDouble();
        System.out.println("Km por litro:");
        double kmPorLitro = sc.nextDouble();
        System.out.println("Preço do litro do diesel:");
        double precoLitroDiesel = sc.nextDouble();
        // Outputs
        double litrosViagem = kmPorLitro * distancia;
        double custoViagem = litrosViagem * precoLitroDiesel;
        System.out.println("Combustível necessário: " + litrosViagem);
        System.out.println("Custo de combustível da viagem: " + custoViagem);

        // Exercício 7
        System.out.println("Quantidade de peças produzidas:");
        int totalPecas = sc.nextInt();
        System.out.println("Qual a capacidfade da caixa:");
        int capacidadeCaixa = sc.nextInt();
        int pecasSobras = totalPecas % capacidadeCaixa;
        int caixasCompletas = totalPecas / capacidadeCaixa;
        System.out.println("Peças sobrando: " + pecasSobras);
        System.out.println("Caixas completas: " + caixasCompletas);

        // Exercício 8
        // input
        System.out.println("Parcela: ");
        double parcela = sc.nextDouble();
        System.out.println("Juros mensal (%):");
        double jurosMensal = sc.nextDouble();
        System.out.println("Período de parcelamento: ");
        int periodoParcelamento = sc.nextInt();
        // Processamento
        double valorJuros = parcela * (jurosMensal / 10);
        double montante = (parcela + jurosMensal) * periodoParcelamento;
        // Output
        System.out.println("Valor dos juros: " + valorJuros);
        System.out.println("Montante final: " + montante);

        // Exercicio 9
        System.out.println("Custo de produção: ");
        double custoProducao = sc.nextDouble();
        double imposto = 0.2;
        // Processamento
        double valorImposto = custoProducao * imposto;
        double custoComImpostos = custoProducao - valorImposto;
        double margemLucro = 0.15;
        double valorLucro = custoComImpostos * margemLucro;
        double precoFinal = valorLucro + custoProducao;
        // outputs
        System.out.println("Custo de produção: R$" + custoProducao);
        System.out.println("Valor dos impostos: R$" + valorImposto);
        System.out.println("Valor do lucro: R$" + valorLucro);
        System.out.println("Valor de venda: R$" + precoFinal);

        // Exercicio 10
        System.out.println("Uptime em segundos:");
        int uptime = sc.nextInt();
        int uptimeMinutos = uptime / 60;
        int uptimeHoras = uptimeMinutos / 60;
        int uptimeDias = uptimeHoras / 24;
        System.out.println("Uptime em minutos: " + uptimeMinutos);
        System.out.println("Uptime em horas: " + uptimeHoras);
        System.out.println("Uptime em dias: " + uptimeDias);

        // Switch Case
        System.out.println("--- Sistema de cadastro ---");
        System.out.println("1. Cadastrar");
        System.out.println("2. Ler cadastros");
        System.out.println("0. Sair");
        int input = sc.nextInt();

        switch(input){
            case 1 -> System.out.println("Iniciando cadastro.");
            case 2 -> System.out.println("Lista de cadastros");
            case 0 -> System.out.println("Até mais!");
            default -> System.out.println("Valor inválido!");
        }
    }
}
