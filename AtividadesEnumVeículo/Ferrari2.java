package AtividadesEnumVeículo;

public class Ferrari2 {

	public static void main(String[] args) {
		Ferrari veiculo1 = new Ferrari1();
		Ferrari veiculo2 = new Ferrari1();

		veiculo1.ligar();
		veiculo1.acelerar();
		veiculo1.frear();
		veiculo1.desligar();
		veiculo1.engatar();

		veiculo2.ligar();
		veiculo2.engatar();
		veiculo2.manobrar();
		veiculo2.acelerar();
		veiculo2.frear();
		veiculo2.desligar();
	}

}
