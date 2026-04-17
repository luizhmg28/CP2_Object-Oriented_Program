package model.cp2;

public class Pacote {
	private String codigo;
	private double peso;
	private String status;
	
	public Pacote(String codigo, double peso, String status) {
		this.setCodigo(codigo);
		this.setPeso(peso);
		this.setStatus(status);
	}
	
	private void setCodigo(String codigo) {
		this.codigo = codigo;
	}
	
	public String getCodigo() {
		return this.codigo;
	}
	
	private void setPeso(double peso) {
		if(peso <= 0) {
			System.out.println("Peso deve ser maior que 0g");
			return;
		}
		this.peso = peso;
	}
	
	public double getPeso() {
		return this.peso;
	}
	
	private void setStatus(String status) {
		this.status = status;
	}
	
	public String getStatus() {
		return this.status;
	}
	
	public void att_status(String new_status) {
		this.setStatus(new_status);
	}
	
}
