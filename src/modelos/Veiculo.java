package modelos;

import interfaces.Pagavel;

public abstract class Veiculo implements Pagavel {
    protected String placa;
    protected String modelo;
    protected int ano;
    protected boolean mensalista;

    public Veiculo(String placa, String modelo, int ano) {
        setPlaca(placa);
        setModelo(modelo);
        setAno(ano);
        this.mensalista = false;
    }

    public abstract double calcularEstadia(int horas);

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        if (placa != null && !placa.trim().isEmpty()) {
            this.placa = placa.trim().toUpperCase();
        }
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        if (modelo != null && !modelo.trim().isEmpty()) {
            this.modelo = modelo.trim();
        }
    }

    public int getAno() {
        return ano;
    }

    public void setAno(int ano) {
        if (ano > 0) this.ano = ano;
    }

    public boolean isMensalista() {
        return mensalista;
    }

    public boolean setMensalista(boolean mensalista) {
        this.mensalista = mensalista;
        return mensalista;
    }
}
