public class VerificacaoDeAprovacao{
	public static void main(String[] args){
		double nota1 = 3;
		double nota2 = 6.5;
		double resultado = (nota1 + nota2) / 2;

		if(resultado >= 6){
			System.out.println("Aluno APROVADO!");
		} else {
			System.out.println("Aluno REPROVADO!");
		}
	}
}