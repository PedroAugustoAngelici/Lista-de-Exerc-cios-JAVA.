package PedroAugusto;
import java.util.Scanner;
public class Paao15 {

	public static void main(String[] args) {
		
		System.out.println("*********************************************");
		System.out.println(" Aluno: Pedro Augusto - RA: 0025415");
		System.out.println(" Classe PAAO 15 - Fatorial de um número (FOR)");
		System.out.println("*********************************************");
		
		System.out.print("Digite um número para calcular o fatorial: ");
		Scanner captura = new Scanner(System.in);
		int num = captura.nextInt();

		int fatorial = 1;
		for (int i = 1; i <= num; i++) {
		    fatorial *= i;
		}
		System.out.println("O fatorial de " + num + " é: " + fatorial);

		
		
		
		
		
		

	}

}