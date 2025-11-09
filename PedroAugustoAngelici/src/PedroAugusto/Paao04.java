package PedroAugusto;

import java.util.Scanner;

public class Paao04 {

	public static void main(String[] args) {
		
		System.out.println("*********************************************");
		System.out.println(" Aluno: Pedro Augusto - RA: 0025415");
		System.out.println(" Classe PAAO 04 - Pode votar?  ");
		System.out.println("*********************************************");

		Scanner captura = new Scanner(System.in);
		
		System.out.println("Qual a sua idade? ");
		int N1 = captura.nextInt();
		
		if (N1 > 16)
			System.out.println("Parabéns, você já pode votar");
		
		else if (N1 == 16)
			System.out.println("Parabéns, você já pode votar");
		else
		System.out.println("Desculpa, você não tem idade o suficiente");
		
		
		
		
	}

}
