package edu.dio.desafio;
import java.util.Locale;
import java.util.Scanner;

public class ContaTerminal {
	public static void main(String args[]) {
		// 1. Criação do objeto scanner 
		Scanner leitor = new Scanner(System.in);
		leitor.useLocale(Locale.US);
		
		System.out.println("Por favor, digite o número da Agência !");
		String agencia = leitor.nextLine();
		
		System.out.println("Digite o numero da Conta!");
		int numero = leitor.nextInt();
		
		// Limpa o buffer do teclado que ficou com o '\n' do nextInt()
		leitor.nextLine();
		System.out.println("Digite um número teste");
		
		int numeroTeste = leitor.nextInt();
		leitor.nextLine();
		
		System.out.println("Digite o Nome do Cliente:");
		String nomeCliente = leitor.nextLine();
		
		System.out.println("por favor, digite o Saldo inicial");
		Double saldo = leitor.nextDouble();
		
		leitor.close();
		
		System.out.println("\nOlá " + nomeCliente + ", obrigado por criar uma conta em nosso banco, sua agência é " + agencia + ", conta " + numero + "e seu saldo " + saldo + "já está disponível para saque");
	}
}
