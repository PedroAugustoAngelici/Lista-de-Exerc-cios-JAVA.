package PedroAugusto;
import java.util.Scanner;
public class Paao30{

	public static void main(String[] args) {
		
		System.out.println("*********************************************");
		System.out.println(" Aluno: Pedro Augusto - RA: 0025415");
		System.out.println(" Classe PAAO 30 - Menu até escolher sair (While)");
		System.out.println("*********************************************");
		
		Scanner entrada = new Scanner(System.in);
		int opcao = 0;

	     System.out.println("====================================");
	        System.out.println("     BEM-VINDO AO ATENDIMENTO VIRTUAL");
	        System.out.println("====================================");

	        while (opcao != 4) {
	            System.out.println("\nMenu de Atendimento:");
	            System.out.println("1 - Informações sobre o site");
	            System.out.println("2 - Falar com um atendente");
	            System.out.println("3 - Fazer cadastro");
	            System.out.println("4 - Encerrar atendimento");
	            System.out.print("Digite a opção desejada: ");
	            opcao = entrada.nextInt();

	            if (opcao == 1) {
	               
	             System.out.println("Somos um site que vincula os cartórios RTDPJ de todo o Brasil, pode realizar seu pedido de registro aqui");
	               
	            }

	            else if (opcao == 2) {
	                System.out.println("O sr(a). pode entrar em contato conosoco através do chat onlie, Whatsaaap ou e-mail");
	               
	            }

	            else if (opcao == 3) {
	                System.out.println("Para fazer o cadastro basta clicar em CADASTRAR-SE na tela de login");
	              
	            }

	            else if (opcao == 4) {
	                System.out.println("Atendimento encerrado, caso possua mais dúvidas entre novamente.");
	         
	            }

	            else {
	                System.out.println(" Ocorreu um erro! Tente novamente.");
	            }
	        }

		
		
		
		
	}
	
	
}