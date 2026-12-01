import java.util.Scanner;
public class atv2 {
	public static void main(String[] args) {

		int  i, maior, menor, pares, impares;
		int [] numeros = new int [10];
		Scanner entrada = new Scanner(System.in);
		
		i = 0;
		pares = 0;
		impares =0;
		
		while (i < 10){
			System.out.print("Informe o número " + i + ": ");
			numeros[i] = entrada.nextInt();
			i = i + 1;
		}
		
		maior = numeros[0];
		menor = numeros[0];
		
		for( i = 0; i < 10; i = i + 1) {
			
			if(numeros[i] > maior){
				maior = numeros[i];
			}
			
			if(numeros[i] < menor){
				menor = numeros[i];
			}
			
			if(numeros[i] % 2 == 0){
				pares = pares + 1;
			}else{
				impares = impares + 1;
			}
		}
		System.out.println("Números cadastrados: ");

		for( i = 0; i < 10; i = i + 1) {
			System.out.println("Número [" +  i + "]: "  + numeros[i]);
		}
		System.out.println("Maior número:" + maior);
		System.out.println("Menor número: " + menor);
		System.out.println("Quantidade de números pares:" + pares);
		System.out.println("Quantidade de números impares: " + impares);
		
	}
}


/*O código lê 10 números inteiros, mostra todos eles e informa qual é o maior, o menor, e quantos são pares e ímpares.*/