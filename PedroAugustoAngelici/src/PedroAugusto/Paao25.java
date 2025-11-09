package PedroAugusto;
import java.util.Scanner;
public class Paao25{

	public static void main(String[] args) {
		
		System.out.println("*********************************************");
		System.out.println(" Aluno: Pedro Augusto - RA: 0025415");
		System.out.println(" Classe PAAO 25 - Tabuada com while (While)");
		System.out.println("*********************************************");
		
		System.out.print("Digite um número para ver a tabuada: ");
		
		Scanner entrada = new Scanner(System.in);
		
		int N1 = entrada.nextInt();

		int i = 1;
		while (i <= 10) {
		    System.out.println(N1 + " x " + i + " = " + (N1 * i));
		    i++;
		}
		
	}
	
	
}