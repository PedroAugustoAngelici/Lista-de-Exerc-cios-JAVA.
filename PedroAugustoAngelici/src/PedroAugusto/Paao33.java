package PedroAugusto;
import java.util.Scanner;
public class Paao33{

	public static void main(String[] args) {
		
		System.out.println("*********************************************");
		System.out.println(" Aluno: Pedro Augusto - RA: 0025415");
		System.out.println(" Classe PAAO 33 -  Menu com opção de sair (Do - While)");
		System.out.println("*********************************************");
		
		int opcoes;
		
		Scanner captura = new Scanner(System.in);

        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1 - Mensagem");
            System.out.println("2 - Sair");
            System.out.print("Escolha uma opção: ");
            opcoes = captura.nextInt();

            if (opcoes == 1) {
                System.out.println("Você escolheu a mensagem!");
            } else if (opcoes != 2) {
                System.out.println("Opção inválida!");
            }

        } while (opcoes != 2);

        System.out.println("Tenha um ótimo dia, até mais");
		
		
		
		
	}
	
	
}