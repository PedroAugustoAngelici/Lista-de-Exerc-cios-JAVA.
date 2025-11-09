package PedroAugusto;
import java.util.Scanner;
public class Paao23{

	public static void main(String[] args) {
		
		System.out.println("*********************************************");
		System.out.println(" Aluno: Pedro Augusto - RA: 0025415");
		System.out.println(" Classe PAAO 23 -  Senha correta (While)");
		System.out.println("*********************************************");

		String senhaCorreta = "1234";
		String senhaDigitada = "";

		Scanner entrada = new Scanner(System.in);
		
		while (!senhaDigitada.equals(senhaCorreta)) {
		    System.out.print("Digite a senha: ");
		    senhaDigitada = entrada.nextLine();
		}

		System.out.println("Senha correta! Acesso permitido.");

		
		
		
		
	}
	
	
}