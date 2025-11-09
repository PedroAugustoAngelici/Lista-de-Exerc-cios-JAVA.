package PedroAugusto;
import java.util.Scanner;
public class Paao32{

	public static void main(String[] args) {
		
		System.out.println("*********************************************");
		System.out.println(" Aluno: Pedro Augusto - RA: 0025415");
		System.out.println(" Classe PAAO 32 - Tabuada de um número  (Do - While)");
		System.out.println("*********************************************");
		
		 Scanner captura = new Scanner(System.in);

	        System.out.print("Digite um número para ver sua tabuada: ");
	        int N1 = captura.nextInt();

	        int i = 1;
	        do {
	            System.out.println(N1 + " x " + i + " = " + (N1 * i));
	            i++;
	        } while (i <= 10);

		
		
		
		
	}
	
	
}