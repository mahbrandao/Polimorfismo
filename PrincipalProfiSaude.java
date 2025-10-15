package polimorfismo;

public class PrincipalProfiSaude {

	public static void main(String[] args) {

		Medico medico = new Medico("Dr Paulo", "Ortopedista", 850, "CRM/SP 123456");
		System.out.println("O médico dísponivel é: " + medico.getNome());
		medico.agendarConsulta();

		System.out.println(" ");

		Dentista dentista = new Dentista("Dra Liliane", "Ortodontia", 350, "CRO/SP 22345");
		System.out.println("O dentista dísponivel é: " + dentista.getNome());
		dentista.agendarConsulta();

		System.out.println(" ");

		Fisioterapeuta fisioterapeuta = new Fisioterapeuta("Dr Adriana", "Neurofuncional", 150, "CREFITO/44532-F");
		System.out.println("O fisioterapeuta é: " + fisioterapeuta.getNome());
		fisioterapeuta.agendarConsulta();

	}

}
