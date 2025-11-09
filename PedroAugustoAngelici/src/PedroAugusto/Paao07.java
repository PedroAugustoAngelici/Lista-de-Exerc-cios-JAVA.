package PedroAugusto;
import java.util.Scanner;
public class Paao07 {

	public static void main(String[] args) {
		
		System.out.println("*********************************************");
		System.out.println(" Aluno: Pedro Augusto - RA: 0025415");
		System.out.println(" Classe PAAO 07 - Triângulo válido ");
		System.out.println("*********************************************");
		
		Scanner ler = new Scanner(System.in);

		System.out.print("Lado A: ");
		int a = ler.nextInt();
		System.out.print("Lado B: ");
		int b = ler.nextInt();
		System.out.print("Lado C: ");
		int c = ler.nextInt();

		if (a + b > c && a + c > b && b + c > a)
			System.out.println("Triângulo válido!");
		else
			System.out.println("Não forma um triângulo.");
		
		
		
		
		
		
		

	}

}
