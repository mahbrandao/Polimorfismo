package polimorfismo;

public class Fisioterapeuta extends ProfissionalSaude {

	private String crefito;

	public Fisioterapeuta(String nome, String especialidade, int valorConsulta, String Crefito) {
		super(nome, especialidade, valorConsulta);
	}

	@Override
	public void agendarConsulta() {
		System.out.println("Sua consulta está agendendada para o dia 15/11");
	}
}
