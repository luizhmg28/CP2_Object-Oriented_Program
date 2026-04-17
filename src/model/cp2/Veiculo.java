package model.cp2;

public class Veiculo {
	private String placa;
	private double capacidade;
	
	public Veiculo(String placa, double capacidade) {
		this.setPlaca(placa);
		this.setCapacidade(capacidade);
	}
	
	private void setPlaca(String placa){
		this.placa = placa;
	}
	
	public String getPlaca() {
		return this.placa;
	}
	
	private void setCapacidade(double capacidade) {
		if(capacidade < 0) {
			System.out.print("Capacidade não pode ser negativa");
			return;
		}
		this.capacidade = capacidade;
	}
	
	public double getCapacidade() {
		return this.capacidade;
	}
}
