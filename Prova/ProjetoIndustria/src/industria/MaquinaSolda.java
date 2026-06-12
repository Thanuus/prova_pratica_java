package industria;

public class MaquinaSolda extends Maquina {
	
	//ATRIBUTOS
	
	private String tipoSolda;

	//GETTERS E SETTERS
	
	public String getTipoSolda() {
		return tipoSolda;
	}

	public void setTipoSolda(String tipoSolda) {
		if (tipoSolda != null && !tipoSolda.trim().isEmpty()) {
			this.tipoSolda = tipoSolda;			
		} else {
			System.out.println("Tipo de solda inválido!");
		}
	}
	
	
	//EXIBIR DADOS
	@Override
	public void exibirDados() {
		super.exibirDados();
		System.out.printf("Tipo de solta: %s%n", tipoSolda);
	}

}
