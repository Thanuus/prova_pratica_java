package industria;

public class Maquina {
	
	//ATRIBUTOS
	
	private String nome;
	private String setor;
	private String status;
	
	//GETTERS E SETTERS
	
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		if (nome != null && !nome.trim().isEmpty()) {
			this.nome = nome;
		} else {
			System.out.println("Nome inválido!");
		}
	}
	
	//
	
	public String getSetor() {
		return setor;
	}
	
	public void setSetor(String setor) {
		if (setor != null && !setor.trim().isEmpty()) {
			this.setor = setor;			
		} else {
			System.out.println("Setor inválido!");
		}
	}
	
	//
	
	public String getStatus() {
		return status;
	}
	
	
	public void setStatus(String status) {
		
		if (status != null && !status.trim().isEmpty()) {
			this.status = status;			
		} else {
			System.out.println("Status inválido!");
		}
	}
	
	//EXIBIR DADOS
	
	public void exibirDados() {
		
		System.out.printf("Nome: %s%n", nome);
		System.out.printf("Setor: %s%n", setor);
		System.out.printf("Status: %s%n", status);
		
	}

}
