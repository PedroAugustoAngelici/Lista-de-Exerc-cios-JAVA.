package PedroAugusto;
import java.util.Scanner;
public class Paao05 {

	public static void main(String[] args) {
		
		System.out.println("*************************************");
		System.out.println(" Aluno: Pedro Augusto - RA: 0025415");
		System.out.println(" Classe PAAO 05 -  Notas e aprovação ");
		System.out.println("*************************************");
		
		Scanner captura = new Scanner (System.in);
		
		System.out.println("Qual foi a nota do aluno no 1º bimestre?  ");
		float N1 = captura.nextFloat();
		
		System.out.println("Qual foi a nota do aluno no 2º bimeste?");
		float N2 = captura.nextFloat();
		
		float aprovacao = (N1+N2) /2;
		
		if (aprovacao < 6)
			System.out.println("Aluno reprovado");
		
			else System.out.println("O aluno foi aprovado"); 
		
		

	}

}
