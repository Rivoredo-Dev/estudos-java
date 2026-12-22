/*
 * Exercício 1 — Conta bancária com cheque especial
 *
 * Operações:
 * - Consultar saldo
 * - Consultar cheque especial
 * - Depositar dinheiro
 * - Sacar dinheiro
 * - Pagar um boleto
 * - Verificar se a conta está usando cheque especial
 *
 * Regras:
 * - A conta tem um limite de cheque especial somado ao saldo.
 * - O limite é definido na criação da conta, pelo valor do primeiro depósito:
 *     - até R$ 500,00: limite de R$ 50,00;
 *     - acima de R$ 500,00: limite de 50% do valor depositado.
 * - Se o cheque especial for usado, a conta cobra, assim que possível,
 *   uma taxa de 20% do valor usado.
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int option;
        System.out.println("Valor do primeiro depósito:");
        double valor = scanner.nextDouble();
        ContaBancaria conta = new ContaBancaria(valor);
        do {
            System.out.println("-------------------\n0 - Sair\n1 - Consultar saldo\n" +
                    "2 - Consultar cheque especial\n3 - Depositar dinheiro\n4 - Sacar dinheiro\n" +
                    "5 - Pagar um boleto\n" +
                    "6 - Verificar se a conta está usando cheque especial");
            option = scanner.nextInt();

            switch (option) {
                case 1 -> System.out.printf("Saldo: R$ %.2f%n ", conta.getSaldo());
                case 2 -> System.out.printf("Cheque Especial: R$ %.2f%n ", conta.getLimiteChequeEspecial());
                case 3 -> {
                    System.out.println("Valor que deseja depositar:");
                    double deposito = scanner.nextDouble();
                    conta.depositar(deposito);
                    System.out.printf("%.2f foi depositado%n", deposito);
                }
                case 4 -> {
                    System.out.println("Valor que deseja sacar:");
                    double saque = scanner.nextDouble();
                    if (conta.sacar(saque)) {
                        System.out.printf("R$ %.2f foi sacado%n", saque);
                    } else {
                        System.out.println("Saldo insuficiente.");
                    }
                }
                case 5 -> {
                    System.out.println("Valor do boleto:");
                    double boleto = scanner.nextDouble();
                    if (conta.pagarBoleto(boleto)) {
                        System.out.println("O boleto foi pago");
                    } else {
                        System.out.println("Saldo insuficiente.");
                    }
                }
                case 6 -> {
                    System.out.println(conta.consultarespecial() ? "Está usando cheque especial" :
                            "Não está usando cheque especial");
                }
                case 0 -> System.out.println("Programa Finalizado.");
                default -> System.out.println("Opção inválida. Escolha um número do menu.");
            }
            System.out.println();

        } while (option != 0);


    }
}
