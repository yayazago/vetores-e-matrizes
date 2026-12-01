import java.util.Scanner;
public class atv1 {
	public static void main(String[] args) {
		
		String disciplina;
		int qtd, i, aprovados, reprovados;
		double soma, media;
		double [] notas = new double [4];
		Scanner entrada = new Scanner(System.in);
		
		soma = 0;
		aprovados = 0;
		reprovados =0;
		
		System.out.print("Informe a quantidade de alunos:");
		qtd = entrada.nextInt();
		System.out.print("Digite a disciplina: ");
		disciplina = entrada.nextLine();
		 entrada.nextInt();

		for( i = 0; i <= qtd; i = i + 1) {
			System.out.print("Digite a nota do aluno" + (i + 1) + ": ");
			notas[i] = entrada.nextDouble();
			soma = soma + notas[i];
			
			if(notas[i] >= 6){
				aprovados = aprovados + 1;
			}else{
				reprovados = reprovados + 1;
			}
		}
		media = soma / qtd;

		for( i = 0; i <= qtd; i = i + 1) {
			System.out.println("Média do aluno [" + (i + 1) + "]: " + notas[i]);
		}
		System.out.println("Disciplina: " + disciplina);
		System.out.println("Média geral: " + media);
		System.out.println("Número de aprovados: " + aprovados);
		System.out.println("Número de reprovados: " + reprovados);
		
	}
}

/*O código lê as notas dos alunos de uma disciplina, calcula a média da turma e conta os aprovados e reprovados.*/