package PedroAugusto;
import java.util.Scanner;
public class Paao39{

	public static void main(String[] args) {
		
		System.out.println("*********************************************");
		System.out.println(" Aluno: Pedro Augusto - RA: 0025415");
		System.out.println(" Classe PAAO 39 -  Validar número entre 1 e 5   (Do - While)");
		System.out.println("*********************************************");
		
        int N1;
        
        Scanner captura = new Scanner(System.in);

        do {
            System.out.print("Digite um número entre 1 e 5: ");
            N1 = captura.nextInt();

            if (N1 < 1 || N1 > 5) {
                System.out.println("Número inválido! Tente novamente.");
            }

        } while (N1 < 1 || N1 > 5);

        System.out.println("O Número digitado é válido digitado: " + N1);
       
		
	}
	
	
}