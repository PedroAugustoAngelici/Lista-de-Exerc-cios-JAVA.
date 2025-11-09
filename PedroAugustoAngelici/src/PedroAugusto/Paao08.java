package PedroAugusto;
import java.util.Scanner;
public class Paao08{

	public static void main(String[] args) {
		
		System.out.println("*********************************************");
		System.out.println(" Aluno: Pedro Augusto - RA: 0025415");
		System.out.println(" Classe PAAO 08 - Login simples ");
		System.out.println("*********************************************");
		
		Scanner captura = new Scanner (System.in);
		
		String usuarioCorreto = "admin";
		String senhaCorreta = "1234";

		System.out.print("Digite o usuário: ");
		String usuario = captura.next();
		System.out.print("Digite sua senha: ");
		String senha = captura.next();

		if (usuario.equals(usuarioCorreto) && senha.equals(senhaCorreta))
			System.out.println("Seja bem vindo!");
		else
			System.out.println("Usuário ou senha incorretos.");

		
		
		
		
		
		
		

	}

}
