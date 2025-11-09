package PedroAugusto;
import java.util.Scanner;
public class Paao22{

	public static void main(String[] args) {
		
		System.out.println("*********************************************");
		System.out.println(" Aluno: Pedro Augusto - RA: 0025415");
		System.out.println(" Classe PAAO 22 - Soma de números até digitar zero (While)");
		System.out.println("*********************************************");
		
		int N1;
		int soma = 0;
		
		Scanner captura = new Scanner(System.in);

		System.out.println("Digite os número que deseja somar: ");
		System.out.println("Digite 0 para finalizar a soma.");
		N1 = captura.nextInt();

		while (N1 != 0) {
		    soma += N1;
		    N1 = captura.nextInt();
		}

		System.out.println("A soma dos números digitados é: " + soma);

		
		
		
		
	}
	
	
}