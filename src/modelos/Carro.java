package modelos;

public class Carro extends Veiculo {
    private static final double PRECO_HORA = 5.0;

    public Carro(String placa, String modelo, int ano) {
        super(placa, modelo, ano);
    }

    @Override
    public double calcularEstadia(int horas) {
        return mensalista ? 10.0 : horas * PRECO_HORA;
    }
}