import java.util.Scanner;
public class TempoDeVidaFumante {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Quanto cigarros você fuma por dia? ");
		int cigarrosDia = sc.nextInt();
		
		System.out.print("Há quantos anos você fuma? ");
		int anos = sc.nextInt();
		
		sc.close();
		
		int totalCigarros = cigarrosDia * 365 * anos;
		int minutosPerdidos = totalCigarros * 10;
		int diasPerdidos = minutosPerdidos / (60 * 24);
		
		System.out.println("Você perdeu aproximadamente " + diasPerdidos + " dias de vida");
		

	}

}