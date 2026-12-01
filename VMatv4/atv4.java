import java.util.Scanner;
public class atv4 {
	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		
		int funcionarios, quantidadeVendas, acimaMeta = 0, abaixoMeta = 0;
		double totalFuncionario, totalEmpresa = 0;
		double [][] vendas;
		double [] totais;
		
		
		System.out.print("Informe a quantidade de funcionarios:");
		funcionarios = entrada.nextInt();
		
		vendas = new	double [funcionarios][];
		totais = new double[funcionarios];

		for(int fila = 0; fila < funcionarios; fila = fila + 1) {
			System.out.print("Informe a quantidade de vendas do funcionario "+ fila+ ": ");
			quantidadeVendas = entrada.nextInt();
			
			vendas[fila] = new double [quantidadeVendas];
			totalFuncionario = 0;
	
			
			for(int coluna = 0; coluna < quantidadeVendas; coluna = coluna + 1){
				System.out.print("Informe o valor da venda ["+ fila+ "]["+ coluna+ "]: R$ ");
				vendas[fila][coluna] = entrada.nextDouble();
				totalFuncionario = totalFuncionario + vendas[fila][coluna];
			}
			
			totais[fila] = totalFuncionario;
			totalEmpresa =  totalEmpresa + totalFuncionario;
			
			if(totais[fila] >= 1000 ){
				acimaMeta = acimaMeta + 1;
			}else{
				abaixoMeta = abaixoMeta + 1;
			}
			entrada.nextLine();
		}
		

		System.out.println("\n===== Vendas cadastradas =====");
	
		for(int fila = 0; fila < funcionarios; fila = fila + 1) {
			System.out.println("Funcionario "+ fila);
			
			for(int coluna = 0; coluna < fila; coluna = coluna + 1) {
				System.out.println("Venda ["+ fila+ "]["+ coluna+ "]: R$ "+ vendas[fila][coluna]);
			}
			System.out.println("Total vendido pelo funcionario: R$ "+ totais[fila]);
		}
		System.out.println("\n===== Resultado da empresa =====");
		System.out.println("Total vendido pela empresa: R$ "+ totalEmpresa);
		System.out.println("Funcionarios com vendas >= R$ 1.000,00: "+ acimaMeta);
		System.out.println("Funcionarios com vendas < R$ 1.000,00: "+ abaixoMeta);
	}
}

/*O código soma as vendas por funcionário, calcula o total da empresa e conta quem atingiu a meta de R$ 1.000,00.*/