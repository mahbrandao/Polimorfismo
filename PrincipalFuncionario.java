package polimorfismo;

public class PrincipalFuncionario {

	public static void main(String[] args) {
		Horista horista = new Horista(2, "Suzane", "(15)99813-7371", 12345, "Rua x");
		System.out.println("Salário do horista é: R$" + horista.calcularSalario(100, 50));

		Jornada jornada = new Jornada(2, "Suzanee", "(15)99813-7371", 12345, "Rua x");
		System.out.println("Salário do jornada é: R$" + jornada.calcularSalario(1000, 0));

		ConsultorPJ consultorPJ = new ConsultorPJ(2, "Suzane", "(15)99813-7371", 12345, "Rua x");
		System.out.println("Salário do consultor PJ é: R$" + consultorPJ.calcularSalario(15000, 1000));
	}

}
