package modelos;

public class Moto extends Veiculo {
    private static final double PRECO_HORA = 3.0;

    public Moto(String placa, String modelo, int ano) {
        super(placa, modelo, ano);
    }

    @Override
    public double calcularEstadia(int horas) {
        return mensalista ? 6.0 : horas * PRECO_HORA;
    }
}
