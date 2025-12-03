package modelos;

public class Caminhonete extends Veiculo {
    private static final double PRECO_HORA = 8.0;

    public Caminhonete(String placa, String modelo, int ano) {
        super(placa, modelo, ano);
    }

    @Override
    public double calcularEstadia(int horas) {
        return mensalista ? 16.0 : horas * PRECO_HORA;
    }
}
