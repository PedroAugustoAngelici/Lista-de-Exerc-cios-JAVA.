package PedroAugusto;
import java.util.Scanner;
public class Paao38{

	public static void main(String[] args) {
		
		System.out.println("*********************************************");
		System.out.println(" Aluno: Pedro Augusto - RA: 0025415");
		System.out.println(" Classe PAAO 38 -  Confirmar saída com 's' com o loop do while  (Do - While)");
		System.out.println("*********************************************");

	      Scanner captura = new Scanner(System.in);
	      char resposta;
	
		        do {
		            System.out.print("Deseja sair do programa? Se sim digte S(sim), caso não queira digite N(não): ");
		            resposta = captura.next().toLowerCase().charAt(0);
		       
		        } while (resposta != 's');

		        System.out.println("Programa encerrado, tenha um ótimo dia!");
		    }
		

	}


	