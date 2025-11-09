package PedroAugusto;
import java.util.Scanner;
public class Paao12 {

	public static void main(String[] args) {
		
		System.out.println("*********************************************");
		System.out.println(" Aluno: Pedro Augusto - RA: 0025415");
		System.out.println(" Classe PAAO 12 - Tabuada de um número (FOR)");
		System.out.println("*********************************************");
		
		System.out.print("Digite um número: ");
		Scanner captura = new Scanner(System.in);
		int num = captura.nextInt();

		for (int i = 1; i <= 10; i++) {
		    System.out.println(num + " x " + i + " = " + (num * i));
		    
		}

		
		
		
		
		
		

	}

}
