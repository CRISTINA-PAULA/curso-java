public class Aplicando{
	public static void main(String[] args){

		int codigoDeSaida = 9;

		for(int codigoCarteirinha = 1; codigoCarteirinha <= 10; codigoCarteirinha++){
			if(codigoCarteirinha == codigoDeSaida){
				break;
			}

			System.out.println(codigoCarteirinha);
		}
		
		for(int codigoCarteirinha = 1; codigoCarteirinha <= 10; codigoCarteirinha++){
			if(codigoCarteirinha == 3 || codigoCarteirinha == 7 || codigoCarteirinha == 10){
				continue;
			}

			System.out.println(codigoCarteirinha);

			System.out.println("Código não aceito");
		}


	}
}