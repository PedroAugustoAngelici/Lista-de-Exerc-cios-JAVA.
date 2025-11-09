package PedroAugusto;
import java.util.Scanner;
public class Paao24{

	public static void main(String[] args) {
		
		System.out.println("*********************************************");
		System.out.println(" Aluno: Pedro Augusto - RA: 0025415");
		System.out.println(" Classe PAAO 24 - Verificar se um número é positivo (While)");
		System.out.println("*********************************************");
	
		int N1 = -1;

		Scanner captura = new Scanner(System.in);

		while (N1 <= 0) {
		    System.out.print("Digite um número positivo: ");
		    N1 = captura.nextInt();
		}

		System.out.println("Número positivo digitado: " + N1);

		
		
		
		
	}
	
	
}