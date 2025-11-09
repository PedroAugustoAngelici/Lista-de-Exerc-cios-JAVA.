package PedroAugusto;
import java.util.Scanner;
public class Paao03 {

	public static void main(String[] args) {

		System.out.println("*************************************");
		System.out.println(" Aluno: Pedro Augusto - RA: 0025415");
		System.out.println(" Classe PAAO 03 -  Maior de dois números ");
		System.out.println("*************************************");
		
		Scanner captura = new Scanner (System.in);
		
		System.out.println("Insira o 1º número: ");
		int n1 = captura.nextInt();
		
		System.out.println("Insira o 2º número: ");
		int n2 = captura.nextInt();
		
		if (n1 > n2)
			System.out.println("O 1º número é maior que o 2º número");
		
		else if (n1 < n2)
			System.out.println("O 2º número é maior que o 1º número");
		
		else 
			System.out.println("Os números são iguais");
	
	}

}
