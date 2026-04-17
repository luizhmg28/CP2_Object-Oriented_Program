package model.cp2;

public class Principal {

	public static void main(String[] args) {

		Caminhao caminhaum = new Caminhao("ABC-1234", 500, 3);
		
		Pacote pacohti = new Pacote("RM564704", 11.7, "Em separação");
		
		Rota rota_do_pacohti = new Rota(pacohti, caminhaum);
		
		rota_do_pacohti.transportar();
	}

}
