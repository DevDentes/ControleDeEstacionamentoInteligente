package view;

import service.EstacionamentoService;
import modelos.*;
import util.Validador;

import javax.swing.JOptionPane;

public class MenuPrincipal {
    private EstacionamentoService service;

    public MenuPrincipal() {
        this.service = new EstacionamentoService();
    }

    public void exibirMenu() {
        String[] opcoes = {
                "1 - Registrar Entrada",
                "2 - Registrar Saída",
                "3 - Listar Vagas",
                "4 - Buscar Veículo",
                "5 - Calcular Valor",
                "6 - Ver Vagas Livres",
                "7 - Virar cliente mensalista",
                "8 - Sair"
        };

        while (true) {
            String escolha = (String) JOptionPane.showInputDialog(null,
                    "Escolha uma opção:", "Sistema de Estacionamento",
                    JOptionPane.QUESTION_MESSAGE, null, opcoes, opcoes[0]);

            if (escolha == null || escolha.startsWith("8")) break;

            switch (escolha.charAt(0)) {
                case '1':
                    registrarEntrada();
                    break;
                case '2':
                    registrarSaida();
                    break;
                case '3':
                    listarVagas();
                    break;
                case '4':
                    buscarVeiculo();
                    break;
                case '5':
                    calcularValor();
                    break;
                case '6':
                    verVagasLivres();
                    break;
                case '7':
                    virarClienteMensalista();
                    break;
            }
        }
    }

    private void registrarEntrada() {
        String[] tipos = {"Carro", "Moto", "Caminhonete"};
        String tipo = (String) JOptionPane.showInputDialog(null, "Tipo do veículo:",
                "Entrada", JOptionPane.QUESTION_MESSAGE, null, tipos, tipos[0]);

        if (tipo == null) return;

        String placa = JOptionPane.showInputDialog("Placa:");
        while (!Validador.validarPlaca(placa)) {
            placa = JOptionPane.showInputDialog("Placa inválida, tente novamente:");
        }
        String modelo = JOptionPane.showInputDialog("Modelo:");
        while (modelo.trim().isEmpty()) {
            modelo = JOptionPane.showInputDialog("Modelo em branco, digite um modelo válido: ");
        }

        String anoStr = JOptionPane.showInputDialog("Ano:");
        while (anoStr == null || anoStr.trim().isEmpty() || !Validador.validarAno(Integer.parseInt(anoStr))) {
            anoStr = JOptionPane.showInputDialog("Ano inválido, tente novamente: ");
        }

        int ano = Integer.parseInt(anoStr);

        Veiculo veiculo = switch (tipo) {
            case "Carro" -> new Carro(placa, modelo, ano);
            case "Moto" -> new Moto(placa, modelo, ano);
            case "Caminhonete" -> new Caminhonete(placa, modelo, ano);
            default -> null;
        };

        if (service.registrarEntrada(veiculo)) {
            JOptionPane.showMessageDialog(null, "Entrada registrada!", "SUCESSO", JOptionPane.PLAIN_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(null, "ERRO AO CADASTRAR, TODAS AS VAGAS ESTÃO OCUPADAS!", "ERRO", JOptionPane.ERROR_MESSAGE);
        }

    }

    private void registrarSaida() {

        String placa = JOptionPane.showInputDialog("Placa do veículo:");
        while (placa == null || placa.trim().isEmpty() || !Validador.validarPlaca(placa)) {
            placa = JOptionPane.showInputDialog("Placa inválida, tente novamente:");
        }

        String horasStr = JOptionPane.showInputDialog("Horas:");
        while (horasStr == null || horasStr.trim().isEmpty()) {
            horasStr = JOptionPane.showInputDialog("Horas inválidas, tente novamente:");
        }
        int horas = Integer.parseInt(horasStr);

        double valor = service.calcularValor(placa, horas);

        int choice = JOptionPane.showConfirmDialog(
                null,
                String.format("Valor total: R$ %.2f\nConfirmar saída?", valor),
                "Confirmar",
                JOptionPane.YES_NO_CANCEL_OPTION
        );

        if (choice != JOptionPane.YES_OPTION) {
            JOptionPane.showMessageDialog(null, "Saída cancelada.");
            return;
        }

        if (service.registrarSaida(placa)) {
            JOptionPane.showMessageDialog(null, "Saída registrada com sucesso!");
        } else {
            JOptionPane.showMessageDialog(null, "Veículo não encontrado!");
        }
    }

    private void listarVagas() {
        JOptionPane.showMessageDialog(null, service.listarVagas());
    }

    private void buscarVeiculo() {
        String placa = JOptionPane.showInputDialog("Placa:");
        Veiculo veiculo = service.buscarPorPlaca(placa);
        if (veiculo != null) {
            JOptionPane.showMessageDialog(null,
                    String.format("Encontrado: %s - %s (%d)",
                            veiculo.getPlaca(), veiculo.getModelo(), veiculo.getAno()));
        } else {
            JOptionPane.showMessageDialog(null, "Veículo não encontrado!");
        }
    }

    private void calcularValor() {
        String placa = JOptionPane.showInputDialog("Placa:");
        String horasStr = JOptionPane.showInputDialog("Horas:");

        if (placa != null && horasStr != null) {
            int horas = Integer.parseInt(horasStr);
            double valor = service.calcularValor(placa, horas);
            JOptionPane.showMessageDialog(null,
                    String.format("Valor a pagar: R$ %.2f", valor));
        }
    }

    private void verVagasLivres() {
        JOptionPane.showMessageDialog(null,
                "Vagas livres: " + service.getVagasLivres());
    }

    private void virarClienteMensalista(){
        String placa = JOptionPane.showInputDialog("Placa do veículo:");
        while (!Validador.validarPlaca(placa)){
            placa = JOptionPane.showInputDialog("Placa do veículo invalida, tente novamente: ");
        }

        if (service.virarClienteMensalista(placa)) {
            JOptionPane.showMessageDialog(null, "Cliente registrado com sucesso!");
        } else {
            JOptionPane.showMessageDialog(null, "Veículo não encontrado!");
        }
    }
}