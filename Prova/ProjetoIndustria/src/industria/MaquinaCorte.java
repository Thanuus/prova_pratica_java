package industria;

public class MaquinaCorte extends Maquina {
	
	//ATRIBUTOS 
	
	private String tipoCorte;
	
	//GETTERS E SETTERS

	public String getTipoCorte() {
		return tipoCorte;
	}

	public void setTipoCorte(String tipoCorte) {
		if (tipoCorte != null && !tipoCorte.trim().isEmpty()) {
			this.tipoCorte = tipoCorte;
		} else {
			System.out.println("Tipo de corte inválido!");
		}
	}
	
	//EXIBIR DADOS
	@Override
	public void exibirDados() {
		System.out.printf("Nome: %s%n", getNome());
		System.out.printf("Setor: %s%n", getSetor());
		System.out.printf("Status: %s%n", getStatus());
		System.out.printf("Tipo de corte: %s%n", tipoCorte);
	}
	
	
}
