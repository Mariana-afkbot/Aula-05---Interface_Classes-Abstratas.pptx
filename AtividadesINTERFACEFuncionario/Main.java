package AtividadesINTERFACEFuncionario;

public class Main {
    public static void main(String[] args) {
        Jornada f1 = new Jornada(1, "Ana", "9999-9999", 101, "Rua A", 25.0, 160);
        Horista f2 = new Horista(2, "Carlos", "8888-8888", 102, "Rua B", 30.0, 100);
        PessoaJuridica f3 = new PessoaJuridica(3, "Empresa X", "7777-7777", 103, "Rua C", 10000.0, 2000.0);

        f1.calculaSalario();
        f2.calculaSalario();
        f3.calculaSalario();
    }
}
