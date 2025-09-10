package AtividadesINTERFACEDiagramaVeiculo;

	public class Ferrari implements Veiculo {

	    @Override
	    public void ligar() {
	        System.out.println("Ferrari ligada.");
	    }

	    @Override
	    public void desligar() {
	        System.out.println("Ferrari desligada.");
	    }

	    @Override
	    public void manobrar() {
	        System.out.println("Ferrari manobrando.");
	    }

	    @Override
	    public void engatar() {
	        System.out.println("Ferrari engatada.");
	    }

	    @Override
	    public void acelerar() {
	        System.out.println("Ferrari acelerando!");
	    }

	    @Override
	    public void frear() {
	        System.out.println("Ferrari freando.");
	    }
	}
