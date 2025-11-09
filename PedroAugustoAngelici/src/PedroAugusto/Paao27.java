package PedroAugusto;
import java.util.Scanner;
public class Paao27{

	public static void main(String[] args) {
		
		System.out.println("*********************************************");
		System.out.println(" Aluno: Pedro Augusto - RA: 0025415");
		System.out.println(" Classe PAAO 27 -  Quantidade de números ímpares digitados (While)");
		System.out.println("*********************************************");
		
		int contadornumeros = 0;
		int i = 1;
		
		Scanner captura = new Scanner(System.in);
		
		while (i <= 10) {
		    System.out.print("Digite o " + i + "º número: ");
		    int N1 = captura.nextInt();
		    if (N1 % 2 != 0) {
		        contadornumeros++;
		    }
		    i++;
		}

		System.out.println("Você digitou " + contadornumeros + " números ímpares.");

		
		
		
		
	}
	
	
}