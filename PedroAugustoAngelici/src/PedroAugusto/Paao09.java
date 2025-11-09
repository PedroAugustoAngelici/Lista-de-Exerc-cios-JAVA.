package PedroAugusto;
import java.util.Scanner;
public class Paao09 {

	public static void main(String[] args) {
		
		System.out.println("*********************************************");
		System.out.println(" Aluno: Pedro Augusto - RA: 0025415");
		System.out.println(" Classe PAAO 09 - Ordem crescente (três números)  ");
		System.out.println("*********************************************");
		
		int a, b, c, ordem;

		Scanner captura = new Scanner (System.in);
		
		System.out.print("Digite o primeiro número: ");
		a = captura.nextInt();
		System.out.print("Digite o segundo número: ");
		b = captura.nextInt();
		System.out.print("Digite o terceiro número: ");
		c = captura.nextInt();

		if (a > b) {
			ordem = a;
			a = b;
			b = ordem;
		}
		if (a > c) {
			ordem = a;
			a = c;
			c = ordem;
		}
		if (b > c) {
			ordem = b;
			b = c;
			c = ordem;
		}

		System.out.println("Ordem crescente: " + a + ", " + b + ", " + c);
	}
		
}


