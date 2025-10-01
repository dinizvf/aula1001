package Atividades;

import java.util.Scanner;

public class ObjetoContaBancaria {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Criando a conta com saldo inicial informado pelo usuário
        System.out.print("Informe o saldo inicial da conta: R$ ");
        double saldoInicial = scanner.nextDouble();
        ContaBancaria conta = new ContaBancaria(saldoInicial);

        System.out.println("Saldo inicial: R$ " + conta.getSaldo());

        // Primeiro depósito
        System.out.print("Informe o valor do primeiro depósito: R$ ");
        double valorDeposito1 = scanner.nextDouble();
        conta.depositar(valorDeposito1);


        System.out.print("Informe o valor do segundo depósito: R$ ");
        double valorDeposito2 = scanner.nextDouble();
        conta.depositar(valorDeposito2);

        System.out.println("Saldo após depósitos: R$ " + conta.getSaldo());

        System.out.print("Informe o valor do saque: R$ ");
        double valorSaque = scanner.nextDouble();
        conta.sacar(valorSaque);

        System.out.println("Saldo final: R$ " + conta.getSaldo());

        scanner.close();
    }
}
