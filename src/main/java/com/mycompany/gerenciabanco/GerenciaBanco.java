package com.mycompany.gerenciabanco;

import java.util.Scanner;

public class GerenciaBanco {

    // ===== CLASSE CONTA (POO) =====
    static class ContaBancaria {

        String nome;
        String sobrenome;
        String cpf;
        double saldo;

        public ContaBancaria(String nome, String sobrenome, String cpf) {
            this.nome = nome;
            this.sobrenome = sobrenome;
            this.cpf = cpf;
            this.saldo = 0.0;
        }

        public void depositar(double valor) {
            if (valor > 0) {
                saldo += valor;
                System.out.println("Depósito realizado com sucesso!");
            } else {
                System.out.println("Valor inválido!");
            }
        }

        public void sacar(double valor) {
            if (valor > 0 && valor <= saldo) {
                saldo -= valor;
                System.out.println("Saque realizado com sucesso!");
            } else {
                System.out.println("Saque inválido ou saldo insuficiente!");
            }
        }

        public void consultarSaldo() {
            System.out.println("Saldo atual: R$ " + saldo);
        }

        public void exibirDados() {
            System.out.println("\n=== DADOS DO CLIENTE ===");
            System.out.println("Nome: " + nome + " " + sobrenome);
            System.out.println("CPF: " + cpf);
        }
    }

    // ===== MAIN =====
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("=== CADASTRO ===");

        System.out.print("Nome: ");
        String nome = sc.nextLine();

        System.out.print("Sobrenome: ");
        String sobrenome = sc.nextLine();

        System.out.print("CPF: ");
        String cpf = sc.nextLine();

        ContaBancaria conta = new ContaBancaria(nome, sobrenome, cpf);

        int opcao;

        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1 - Consultar saldo");
            System.out.println("2 - Depositar");
            System.out.println("3 - Sacar");
            System.out.println("4 - Exibir dados");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");

            opcao = sc.nextInt();

            switch (opcao) {

                case 1:
                    conta.consultarSaldo();
                    break;

                case 2:
                    System.out.print("Valor do depósito: ");
                    double dep = sc.nextDouble();
                    conta.depositar(dep);
                    break;

                case 3:
                    System.out.print("Valor do saque: ");
                    double saq = sc.nextDouble();
                    conta.sacar(saq);
                    break;

                case 4:
                    conta.exibirDados();
                    break;

                case 0:
                    System.out.println("Encerrando sistema... até logo!");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);

        sc.close();
    }
}