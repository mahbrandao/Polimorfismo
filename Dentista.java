package polimorfismo;

public class Dentista extends ProfissionalSaude {

	private String cro;

	public Dentista(String nome, String especialidade, int valorConsulta, String cro) {
		super(nome, especialidade, valorConsulta);
	}

	@Override
	public void agendarConsulta() {
		System.out.println("Sua consulta está agendendada para o dia 30/10");
	}
}
