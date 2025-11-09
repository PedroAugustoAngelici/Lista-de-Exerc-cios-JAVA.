package PedroAugusto;
import java.util.Scanner;
public class Paao40{

	public static void main(String[] args) {
		
		System.out.println("*********************************************");
		System.out.println(" Aluno: Pedro Augusto - RA: 0025415");
		System.out.println(" Classe PAAO 40 -   Ler números e mostrar o maior (até digitar negativo)   (Do - While)");
		System.out.println("*********************************************");
	  
	        int N1;
	        int maior = Integer.MIN_VALUE;
	        
		     Scanner captura = new Scanner(System.in);


	        do {
	            System.out.print("Digite um número:      (Para encerrar digite um número negativo)");
	            N1 = captura.nextInt();

	            if (N1 >= 0 && N1 > maior) {
	                maior = N1;
	            }

	        } while (N1 >= 0);

	        if (maior == Integer.MIN_VALUE) {
	            System.out.println("Nenhum número positivo foi digitado.");
	        } else {
	            System.out.println("O maior número positivo digitado foi: " + maior);
	        }
		
		
		
		
	}
	
	
}