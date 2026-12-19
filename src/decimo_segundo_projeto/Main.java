package decimo_segundo_projeto;

import java.util.Scanner;

public class Main{

	public static void main(String[] args) {
		
		Scanner entrada = new Scanner(System.in);
		
		int codigo = 0;
		int valor_alcool = 0; 
		int valor_gasolina = 0;
		int valor_diesel = 0;
	
		while (codigo != 4) {
		
			codigo = entrada.nextInt();
		
		if (codigo == 1) {
			valor_alcool++;
		}else if (codigo ==2) {
				valor_gasolina++;
		}else if (codigo ==3) {
			valor_diesel++;
		}else if (codigo != 4) {
			System.out.println("Código Inválido!");
		
		
		}
		
		}
	System.out.println("MUITO OBRIGADO");
	System.out.println("Alcool: " + valor_alcool);
	System.out.println("Gasolina: " + valor_gasolina);
	System.out.println("Diesel:" + valor_diesel);
	}
	
}
