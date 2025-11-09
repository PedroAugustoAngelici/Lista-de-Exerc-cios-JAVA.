package PedroAugusto;
import java.util.Scanner;
public class Paao34{

	public static void main(String[] args) {
		
		System.out.println("*********************************************");
		System.out.println(" Aluno: Pedro Augusto - RA: 0025415");
		System.out.println(" Classe PAAO 34 - Pedir senha até acertar  (Do - While)");
		System.out.println("*********************************************");
		
		 Scanner captura = new Scanner(System.in);
	        int senha;

	        do {
	            System.out.print("Digite a senha: ");
	            senha = captura.nextInt();

	            if (senha != 1234) {
	                System.out.println("Senha incorreta, tente novamente.");
	            }
	        } while (senha != 1234);

	        System.out.println("Acesso liberado!");
		
		
		
		
	}
	
	
}