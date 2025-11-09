package PedroAugusto;
import java.util.Scanner;
public class Paao20{

	public static void main(String[] args) {
		
		System.out.println("*********************************************");
		System.out.println(" Aluno: Pedro Augusto - RA: 0025415");
		System.out.println(" Classe PAAO 20 -  Números de Fibonacci (n termos) (FOR)");
		System.out.println("*********************************************");
		
		System.out.print("Quantos termos da sequência de Fibonacci deseja exibir? ");
		Scanner entrada = new Scanner(System.in);
		
		int n = entrada.nextInt();

		int a = 0, b = 1;

		System.out.print("Sequência de Fibonacci: ");
		for (int i = 1; i <= n; i++) {
		    System.out.print(a + " ");
		    int proximo = a + b;
		    a = b;
		    b = proximo;
		}

		
		
		
		
	}
	
	
}