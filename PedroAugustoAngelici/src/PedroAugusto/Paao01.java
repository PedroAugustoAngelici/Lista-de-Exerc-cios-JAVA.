package PedroAugusto;
import java.util.Scanner;
public class Paao01 {

	public static void main(String[] args) {
		
		
		System.out.println("*********************************************");
		System.out.println(" Aluno: Pedro Augusto - RA: 0025415");
		System.out.println(" Classe PAAO 02 -  Par ou ímpar ");
		System.out.println("*********************************************");
		
		Scanner captura = new Scanner(System.in);
		
		System.out.println("Insira um número: ");
		int numero = captura.nextInt();
		
		if (numero < 0)
			System.out.println("O número é negativo");
		 
		else if (numero > 0)
			System.out.println("O número é positivo");
		
		else 
			System.out.println("O número é 0 ");

		

	}

}
