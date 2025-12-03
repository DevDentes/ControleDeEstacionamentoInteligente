package service;

import modelos.Veiculo;

import java.util.ArrayList;

public class EstacionamentoService {
    private ArrayList<Veiculo> vagas;
    private static final int TOTAL_VAGAS = 50;

    public EstacionamentoService() {
        this.vagas = new ArrayList<>();
    }

    public boolean registrarEntrada(Veiculo veiculo) {
        if (vagas.size() >= TOTAL_VAGAS) {
            return false;
        }
        ;
        if (buscarPorPlaca(veiculo.getPlaca()) != null) {
            return false;
        }
        ;
        return vagas.add(veiculo);
    }

    public boolean registrarSaida(String placa) {
        Veiculo veiculo = buscarPorPlaca(placa);
        if (veiculo != null) {
            return vagas.remove(veiculo);
        }
        return false;
    }

    public double calcularValor(String placa, int horas) {
        Veiculo veiculo = buscarPorPlaca(placa);
        return veiculo != null ? veiculo.calcularEstadia(horas) : 0.0;
    }

    public String listarVagas() {
        String texto = "=== VAGAS OCUPADAS ===\n";

        for (int i = 0; i < vagas.size(); i++) {
            Veiculo v = vagas.get(i);
            texto += String.format("%d - %s | %s | %d\n",
                    i + 1, v.getPlaca(), v.getModelo(), v.getAno());
        }

        return texto;
    }

    public Veiculo buscarPorPlaca(String placa) {
        return vagas.stream()
                .filter(v -> v.getPlaca().equalsIgnoreCase(placa))
                .findFirst()
                .orElse(null);
    }

    public int getVagasLivres() {
        return TOTAL_VAGAS - vagas.size();
    }

    public boolean virarClienteMensalista(String placa) {
        Veiculo veiculo = buscarPorPlaca(placa);
        if (veiculo != null) {
            veiculo.setMensalista(true);
            return true;
        }

        return false;
    }
}