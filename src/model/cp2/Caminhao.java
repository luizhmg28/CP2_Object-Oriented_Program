package model.cp2;

public class Caminhao extends Veiculo {
	private int eixos;
	
	public Caminhao(String placa, double capacidade, int eixos) {
		
		super(placa, capacidade);
		
		this.setEixos(eixos);
	}
	
	private void setEixos(int eixos) {
		if(eixos <= 0) {
			System.out.print("Quantidade de eixos deve ser maior que 0");
			return;
		}
		this.eixos = eixos;
	}
	
	public int getEixos() {
		return this.eixos;
	}
}