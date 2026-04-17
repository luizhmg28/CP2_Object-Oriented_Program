package model.cp2;

public class Rota {
	private Pacote pacote;
	private Veiculo veiculo;
	
	public Rota(Pacote pacote, Veiculo veiculo){
		this.pacote = pacote;
		this.veiculo = veiculo;
	}
	
	public void transportar() {
		if(this.pacote.getPeso() > this.veiculo.getCapacidade()) {
			System.out.print("Peso do pacote excede a capacidade do veículo");
			return;
		}
		
		System.out.println("Levando pacote " + this.pacote.getCodigo() + " no veículo " + this.veiculo.getPlaca()); }
}