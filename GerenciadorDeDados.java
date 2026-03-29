public class GerenciadorDeDados{
	
	String nome;
	String cargo;
	int idade;

	public static void main(String[] args){

		GerenciadorDeDados funcionario1 = new GerenciadorDeDados();
		funcionario1.nome = "João";
		funcionario1.cargo = "Desenvolvedor";
		funcionario1.idade = 30;

		GerenciadorDeDados funcionario2 = new GerenciadorDeDados();
		funcionario2.nome = "Milena";
		funcionario2.cargo = "Atendente";
		funcionario2.idade = 25;

		GerenciadorDeDados funcionario3 = new GerenciadorDeDados();
		funcionario3.nome = "Miguel";
		funcionario3.cargo = "Gerente De TI";
		funcionario3.idade = 38;


		System.out.println("Nome: " + funcionario1.nome);
		System.out.println("Cargo: " + funcionario1.cargo);
		System.out.println("Idade: " + funcionario1.idade);

		System.out.println("----------------------------------------------");

		System.out.println("Nome: " + funcionario2.nome);
		System.out.println("Cargo: " + funcionario2.cargo);
		System.out.println("Idade: " + funcionario2.idade);

		System.out.println("-------------------------------------------------");

		System.out.println("Nome: " + funcionario3.nome);
		System.out.println("Cargo: " + funcionario3.cargo);
		System.out.println("Idade: " + funcionario3.idade);


	}
}