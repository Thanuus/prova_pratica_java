package industria;

public class App {

	public static void main(String[] args) {
		
		//OBJETOS
		
		MaquinaCorte maquinaCorte1 = new MaquinaCorte();
		
		MaquinaSolda maquinaSolda1 = new MaquinaSolda();
		
		//ATRIBUIR VALORS
		
		maquinaCorte1.setNome("Cortadora CNC 01");
		maquinaCorte1.setSetor("Corte");
		maquinaCorte1.setStatus("Em operação");
		maquinaCorte1.setTipoCorte("Laser");
		
		maquinaSolda1.setNome("Soldadora MIG 02");
		maquinaSolda1.setSetor("Soldagem");
		maquinaSolda1.setStatus("Disponível");
		maquinaSolda1.setTipoSolda("MIG");
		
		//EXIBIR DADOS
		
		maquinaCorte1.exibirDados();
		System.out.println("");
		maquinaSolda1.exibirDados();
	}

}
