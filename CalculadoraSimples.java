public class CalculadoraSimples{
	public static void main(String[] args){
		int a = 10;
		int b = 2;
		int soma = a + b;

		System.out.println("A soma entre " + a + "+" + b + " = " + soma );
		System.out.println("A subtração entre: " + a + " - " + b + " = " + (a-b));
		System.out.println("A multiplicação entre: " + a + " * " + b + " = " + a*b);
		System.out.println("A divisão entre: " + a + " / " + b + " = " + a/b);
		System.out.println("O resto da divisão entre: " + a + " % " + b + " = " + a%b);
	}
}