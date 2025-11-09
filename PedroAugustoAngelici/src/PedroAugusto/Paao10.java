package PedroAugusto;
import java.util.Scanner;
public class Paao10 {

	public static void main(String[] args) {
		
		System.out.println("*********************************************");
		System.out.println(" Aluno: Pedro Augusto - RA: 0025415");
		System.out.println(" Classe PAAO 10 - Ano bissexto ");
		System.out.println("*********************************************");
		
		    
		   Scanner ano = new Scanner (System.in);
		   System.out.println("Digite o ano: ");
		    
		   int N1 = ano.nextInt();
		    
		    if (N1 % 400 == 0)
	            System.out.println("N1 bissexto.");
	        
		    else if (N1 % 4 == 0 && N1 % 100 != 0)
	            System.out.println("O ano é bissexto.");
	        
		    else
	            System.out.println("O ano não é bissexto.");
		
		
	

	}

}
