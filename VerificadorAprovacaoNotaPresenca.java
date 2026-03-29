public class VerificadorAprovacaoNotaPresenca{
	public static void main(String[] args){

		int frequencia = 70;

		double nota1 = 7;
		double nota2 = 8;

		double resultado = (nota1 + nota2) / 2;

		if(resultado >= 7 && frequencia >= 75){
			System.out.println("Aluno APROVADO!");
		} else {
			System.out.println("Aluno REPROVADO!");
			
		}
	}
}