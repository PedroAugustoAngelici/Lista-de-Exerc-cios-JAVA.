package PedroAugusto;
import java.util.Scanner;
public class Paao19{

	public static void main(String[] args) {
		
		System.out.println("*********************************************");
		System.out.println(" Aluno: Pedro Augusto - RA: 0025415");
		System.out.println(" Classe PAAO 19 - Verificar se um número é primo (FOR)");
		System.out.println("*********************************************");
		
		System.out.print("Digite um número: ");
		Scanner captura = new Scanner(System.in);
		
		int N1 = captura.nextInt();
		int divisores = 0;

		for (int i = 1; i <= N1; i++) {
			if (N1 % i == 0)
				divisores++;
		}

		if (divisores == 2)
			System.out.println("O número " + N1 + " é primo!");
		else
			System.out.println("O número " + N1 + " não é primo.");
		
		
		
	}
	
	
}