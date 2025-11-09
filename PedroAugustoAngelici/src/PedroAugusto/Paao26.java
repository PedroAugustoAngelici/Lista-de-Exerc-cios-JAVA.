package PedroAugusto;
import java.util.Scanner;
public class Paao26{

	public static void main(String[] args) {
		
		System.out.println("*********************************************");
		System.out.println(" Aluno: Pedro Augusto - RA: 0025415");
		System.out.println(" Classe PAAO 26 -  Número primo com while (While)");
		System.out.println("*********************************************");
		
		System.out.print("Digite um número: ");
		
		System.out.print("Digite um número: ");
		
		Scanner captura = new Scanner(System.in);		

		int N1= captura.nextInt();

		int i = 1, divisores = 0;

		while (i <= N1) {
			if (N1% i == 0)
				divisores++;
			i++;
		}

		if (divisores == 2)
			System.out.println("O número é " + N1+ " é primo!");
		else
			System.out.println("O número é " + N1+ " não é primo.");
	
		
		
		
		
	}
	
	
}