package PedroAugusto;
import java.util.Scanner;
public class Paao37{

	public static void main(String[] args) {
		
		System.out.println("*********************************************");
		System.out.println(" Aluno: Pedro Augusto - RA: 0025415");
		System.out.println(" Classe PAAO 37 - Soma até o número ser múltiplo de 10  (Do - While)");
		System.out.println("*********************************************");
		
	       int N1, soma = 0;
	        
	       Scanner captura = new Scanner(System.in);
	        
	        do {
	            System.out.print("Digite um número para ser somado: " + "\nPara encerrar sua soma, digite um múltiplo de 10");
	            N1 = captura.nextInt();
	            soma += N1;
	        } while (N1 % 10 != 0);

	        System.out.println("Soma total dos números digitados: " + soma);
		
		
		
		
	}
	
	
}