package PedroAugusto;
import java.util.Scanner;
public class Paao29{

	public static void main(String[] args) {
		
		System.out.println("*********************************************");
		System.out.println(" Aluno: Pedro Augusto - RA: 0025415");
		System.out.println(" Classe PAAO 28 -  Contar dígitos de um número (While)");
		System.out.println("*********************************************");

		System.out.print("Digite um número positivo: ");
		
		Scanner captura = new Scanner(System.in);
		
		int N1 = captura.nextInt();

		int contadornumeros = 0;

		if (N1 == 0) contadornumeros = 1;
		else {
		    while (N1 > 0) {
		        N1 /= 10;
		        contadornumeros++;
		    }
		}

		System.out.println("O número possui " + contadornumeros + " dígito(s).");

		
		
		
		
	}
	
	
}