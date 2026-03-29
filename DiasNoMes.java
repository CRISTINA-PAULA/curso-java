public class DiasNoMes{
	public static void main(String[] args){
		String mes = "Abril";

		String quantidadeDeDiaMes = switch(mes){
			case  "Janeiro", "Março", "Maio", "Julho", "Agosto", "Outubro", "Dezembro" -> "O número de dias é 31";
				
			case  "Abril", "Junho", "Novembro" -> "O número de dias é 30";

			case  "Fevereiro" -> "O números de dia é 28";

			default -> "Mês Desconhecido!";
		};

		System.out.println(quantidadeDeDiaMes);


	}
}