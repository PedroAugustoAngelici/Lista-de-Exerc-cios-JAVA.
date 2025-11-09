package PedroAugusto;
import java.util.Scanner;
public class Paao35{

	public static void main(String[] args) {
		
		System.out.println("*********************************************");
		System.out.println(" Aluno: Pedro Augusto - RA: 0025415");
		System.out.println(" Classe PAAO 35 - Número positivo obrigatório  (Do - While)");
		System.out.println("*********************************************");
		
        Scanner captura = new Scanner(System.in);
        int N1;

        do {
            System.out.print("Digite um número positivo: ");
            N1 = captura.nextInt();

            if (N1 <= 0) {
                System.out.println("Número inválido! Digite novamente.");
            }

        } while (N1 <= 0);

        System.out.println("Número positivo aceito: " + N1);

		
		
		
		
	}
	
	
}