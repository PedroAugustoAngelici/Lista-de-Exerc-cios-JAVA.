package PedroAugusto;
import java.util.Scanner;

public class Paao06 {

	public static void main(String[] args) {
	
		
		System.out.println("*********************************************");
		System.out.println(" Aluno: Pedro Augusto - RA: 0025415");
		System.out.println(" Classe PAAO 06 - Múltiplo de 3 e/ou 5");
		System.out.println("*********************************************");
		
		Scanner captura = new Scanner(System.in);
		
		System.out.println("Insira um número: ");
		int N1 = captura.nextInt();
		
		if (N1%3==0)
			System.out.println("O número é múltiplo de 3");
		
		else if (N1%5==0)
			System.out.println("O número é múltiplo de 5");
		
		else if (N1%3==0&&N1%5==0)
		System.out.println("O número é múltiplo de 3 e 5");
    
		else
		
			System.out.println("O número não múltiplo nem de 3 nem de 5");

	
	}

}
