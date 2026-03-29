public class ControleEstoquePadaria {
	public static void main (String[] args){

		int quantidadeFarinha = 6;
		int quantidadeAcucar = 8;

		int vendaFarinha = 2;

		int totalFarinha = quantidadeFarinha - vendaFarinha;

		int reposicaoAcucar = 3;
		int totalAcucar = quantidadeAcucar + reposicaoAcucar;


		System.out.println("A quantidade de farinha é " + quantidadeFarinha );
		System.out.println("Padaria vendeu " + vendaFarinha + " e total ficou " + totalFarinha);
		System.out.println("Quantidade de açucar é " + quantidadeAcucar);
		System.out.println("Quantidade de açucar depois da reposição " + totalAcucar);
	}
}