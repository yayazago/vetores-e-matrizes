import java.util.Scanner;
public class atv3 {
	public static void main(String[] args) {
		
		int quantidadeAlunos, quantidadeDisciplinas, aprovados = 0, reprovados = 0;
		double mediaGeral, somaNotas = 0, somaMedias = 0;
		String [] nomes;
		double [][] notas ;
		double [] medias;
		Scanner entrada = new Scanner(System.in);
		
		System.out.print("Quantidade de alunos:");
		quantidadeAlunos = entrada.nextInt();
		
		System.out.print("Quantidade de disciplinas: ");
		quantidadeDisciplinas = entrada.nextInt();
		entrada.nextLine();
		
		nomes = new String[quantidadeAlunos];
		notas = new	double [quantidadeAlunos][quantidadeDisciplinas];
		medias = new double[quantidadeAlunos];

		for(int aluno = 0; aluno < quantidadeAlunos; aluno = aluno + 1) {
			System.out.print("Nome do aluno " + (aluno + 1) + ": ");
			nomes[aluno] = entrada.nextLine();
	
			
			for(int disciplina = 0; disciplina < quantidadeDisciplinas; disciplina = disciplina + 1){
				System.out.print("Nota da disciplina "+ (disciplina + 1)+ " para "+ nomes[aluno]+ ": ");
				notas[aluno][disciplina] = entrada.nextDouble();
				somaNotas = somaNotas + notas[aluno][disciplina];
			}
			
			medias[aluno] = somaNotas / quantidadeDisciplinas;
			somaMedias = somaMedias + medias[aluno];
			
			if(medias[aluno] >= 6.0 ){
				aprovados = aprovados +1;
			}else{
				reprovados = reprovados + 1;
			}
			entrada.nextLine();
		}
		
		mediaGeral = somaMedias / quantidadeAlunos;

		System.out.println("\n===== RELATORIO DA TURMA =====");
	
		for(int aluno = 0; aluno < quantidadeAlunos; aluno = aluno + 1) {
			System.out.println("Aluno: " + nomes[aluno]);
			
			for(int disciplina = 0; disciplina < quantidadeDisciplinas; disciplina = disciplina + 1) {
				System.out.println("Disciplina"+ (disciplina + 1)+ ": "+ notas[aluno][disciplina]);
			}
			System.out.println("Media individual: " + medias[aluno]);
		}
		System.out.println("Media geral da turma: " + mediaGeral);
		System.out.println("Alunos com media igual ou superior a 6,0: " + aprovados);
		System.out.println("Alunos com media inferior a 6,0: " + reprovados);
	}
}

/*O código lê as notas de vários alunos em múltiplas disciplinas, calcula a média individual de cada um, a média geral da turma e contabiliza os aprovados e reprovados.*/